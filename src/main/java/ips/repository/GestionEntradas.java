
package ips.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

import ips.model.PedidoEntradas;
import ips.service.FacturaService;
import ips.util.Database;

public class GestionEntradas {
	private static Database db = new Database();
	
	private final String[] tribunas = new String[] {"A","B","C","D"};
	private final String[] secciones = new String[] {"A","B","C","D","E","F"};
	private final int maxFilas = 10;
	private final int maxAsientosFila = 15;
	SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
	
	public static final int PRECIO_UNIDAD = 30; 
	private static final float DESCUENTO_EDAD = 0.33f;
	
	
	private static final String ASIENTOS_LIBRES_EN_FILA = "Select sum(asientos) from entradas where tribuna = ? and seccion = ? and fila = ?";

	private static final String GUARDAR_ASIENTOS = "INSERT INTO Entradas (id,tribuna,seccion,fila,asientos,asientoInicial,asientoFinal,precio) values (?,?,?,?,?,?,?,?)";
	
	private static final String GUARDAR_FACTURA = "INSERT INTO Facturas (id,importe,fecha_venta,concepto) values (?,?,?,'ENTRADA')";
	
	private static final String TABLA_MOSTRAR = "Select * from entradas";
	
	private static final String TABLA_MOSTRAR2 = "Select * from facturas";

	
		
	
	public String[] getTribunas() {
		return tribunas;
	}
	
	public String[] getSecciones() {
		return secciones;
	}

	public int getMaxFilas() {
		return maxFilas;
	}

	public int getMaxAsientosFila() {
		return maxAsientosFila;
	}

	public boolean compra(String tribuna, String seccion, int asientos) {
		PedidoEntradas pedido = getFila(tribuna,seccion,asientos);
		if(pedido == null) {
			return false;
		}
		guardarPedido(pedido);
		guardarFactura(pedido);
		return true;
		
	}

	private void guardarPedido(PedidoEntradas pedido) {
		if (pedido.isFull()) {
			try(Connection con = db.getConnection();
					PreparedStatement pst = con.prepareStatement(GUARDAR_ASIENTOS);){ //INSERT INTO Entradas (id,tribuna,seccion,fila,asientos,asientoInicial,asientoFinal,precio) values (?,?,?,?,?,?,?,?)
					pst.setInt(1, generateID(pedido));
					pst.setString(2, pedido.getTribuna());
					pst.setString(3, pedido.getSeccion());
					pst.setInt(4, pedido.getFila());
					pst.setInt(5, pedido.getAsientos());
					pst.setInt(6, pedido.getAsientoInicial());
					pst.setInt(7, pedido.getAsientoFinal());
					pst.setInt(8, pedido.getPrecio());
					
					pst.execute();
				} catch (SQLException e) {
					e.printStackTrace();
			}
		}
		
	}

	private void guardarFactura(PedidoEntradas pedido) {
		if (pedido.isFull()) {
			FacturaService fs = new FacturaService();
			fs.finalizarCompraEntradas(pedido.getPrecio());
		}
	}

	private int generateID(PedidoEntradas pedido) {
		return (pedido.getTribuna() + pedido.getSeccion() + pedido.getFila() + pedido.getAsientoInicial()).hashCode();
	}
	
	

	private PedidoEntradas getFila(String tribuna, String seccion, int asientos) {
	    int fila = -1;  
	    int asientoInicial = -1;
	    int asientoFinal = -1;

	    try (Connection con = db.getConnection()) {
	        for (int i = 1; i <= maxFilas; i++) {
	            PreparedStatement pst = con.prepareStatement(ASIENTOS_LIBRES_EN_FILA);
	            pst.setString(1, tribuna);
	            pst.setString(2, seccion);
	            pst.setInt(3, i); // fila
	            ResultSet rs = pst.executeQuery();

	            int asientosOcupados = 0;
	            if (rs.next()) {
	                asientosOcupados = rs.getInt(1); // Obtener la suma de asientos
	            }

	            int asientosDisponibles = maxAsientosFila - asientosOcupados;

	            if (asientosDisponibles >= asientos) {
	                fila = i;
	                asientoInicial = asientosOcupados + 1;
	                asientoFinal = asientoInicial + asientos - 1;
	                return new PedidoEntradas(tribuna, seccion, fila, asientos, asientoInicial, asientoFinal);
	            }

	            rs.close();
	            pst.close();
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return null;
	}
	
	public static void printResultSet(ResultSet resultSet) throws SQLException {
        // Obtiene los metadatos del ResultSet para obtener el número de columnas
        ResultSetMetaData metaData = resultSet.getMetaData();
        int columnCount = metaData.getColumnCount();

        // Imprime los nombres de las columnas
        for (int i = 1; i <= columnCount; i++) {
            System.out.print(metaData.getColumnName(i) + "\t");
        }
        System.out.println();

        // Recorre el ResultSet e imprime cada fila
        while (resultSet.next()) {
            for (int i = 1; i <= columnCount; i++) {
                System.out.print(resultSet.getObject(i) + "\t");
            }
            System.out.println();
        }
    }
	
	public void mostrarTabla() {
		try(Connection con = db.getConnection()){
				Statement st = con.createStatement();
				ResultSet rs = st.executeQuery(TABLA_MOSTRAR);
				printResultSet(rs);
			
				
			} catch (SQLException e) {
				e.printStackTrace();
		}
		
		try(Connection con = db.getConnection()){
			Statement st = con.createStatement();
			ResultSet rs = st.executeQuery(TABLA_MOSTRAR2);
			printResultSet(rs);
		
			
		} catch (SQLException e) {
			e.printStackTrace();
	}
	}
	
	public boolean[][] generarMatrizAsientosSeccion(String tribuna,String seccion){
		boolean[][] res = new boolean[maxFilas][maxAsientosFila]; //False = libre true = ocupado
		try (Connection con = db.getConnection()) {
			String query = "select * from entradas where tribuna = ? and seccion = ?";
	            PreparedStatement pst = con.prepareStatement(query);
	            pst.setString(1, tribuna);
	            pst.setString(2, seccion);
	            ResultSet rs = pst.executeQuery();
	            int com = 0;
	            while (rs.next()) {
	            	System.out.println(++com);
	                int fila = rs.getInt("fila") - 1;
	                int asientoI = rs.getInt("asientoInicial") - 1;
	                int asientoF = rs.getInt("asientoFinal") - 1;
	                for(int i = asientoI;i <=asientoF;i++) {
	                	res[fila][i] = true;
	                }
	            }
	            rs.close();
	            pst.close();
	        
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
		//mostrarTabla();
		
		return res;
	}
	
	//--------------------------ABONOS-------------------------------------

	public float getPrecioAbono(Date date, String tribuna) {
		float precio = 0;
		switch(tribuna) {
		case "A":
			
		case "D":
			precio = 300;
			break;
		case "B":
			precio = 400;
			break;
		case "C":
			precio = 500;
			break;
		}
		float descuento = calcularDescuentoPorEdad(date);
		
		return precio - precio*descuento;
	}
	
	private float calcularDescuentoPorEdad(Date date) {
		
	    if (date == null) {
	        return 0; 
	    }
	    
	    LocalDate dateLocal = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
	    LocalDate fechaActual = LocalDate.now();
	    
	    int edad = fechaActual.getYear() - dateLocal.getYear();
	    
	    
	    if (dateLocal.plusYears(edad).isAfter(fechaActual)) {
	        edad--;
	    }
	    
	    
	    return (edad < 18 || edad >= 65) ? DESCUENTO_EDAD : 0;
	}

	public void compraAbono(String nombre, String apellidos, String telefono, String direccion, Date fechaNacimiento,
			String tribuna, String seccion, double precio) {
		//Comprar abono
	}
	

}
	

