
package ips.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;

import ips.model.PedidoEntradas;
import ips.util.Database;

public class GestionEntradas {
	private static Database db = new Database();
	
	private final String[] tribunas = new String[] {"A","B","C","D"};
	private final String[] secciones = new String[] {"A","B","C","D","E","F"};
	private final int maxFilas = 10;
	private final int maxAsientosFila = 15;
	public static final int PRECIO_UNIDAD = 30; 
	
	private static final String ASIENTOS_LIBRES_EN_FILA = "Select sum(asiento) from entradas where tribuna = ? and seccion = ? and fila = ?";

	private static final String GUARDAR_ASIENTOS = "INSERT INTO Entradas (id,tribuna,seccion,fila,asientos,asientoInicial,asientoFinal,precio) values (?,?,?,?,?,?,?,?)";
	
	private static final String TABLA_MOSTRAR = "Select * from entradas";
		

	
	
	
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
		return true;
		
	}

	private boolean guardarPedido(PedidoEntradas pedido) {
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
					
					pst.executeQuery();
					return true;
				} catch (SQLException e) {
					e.printStackTrace();
			}
		}
		return false;
		
	}

	private int generateID(PedidoEntradas pedido) {
		System.out.println(pedido.getTribuna() + pedido.getSeccion() + pedido.getFila() + pedido.getAsientoInicial());
		return Integer.parseInt(pedido.getTribuna() + pedido.getSeccion() + pedido.getFila() + pedido.getAsientoInicial());
	}

	private PedidoEntradas getFila(String tribuna, String seccion, int asientos) {
		int fila;
		int asientoInicial;
		int asientoFinal;
		for(int i = 1;i<=15;i++) {
			try(Connection con = db.getConnection();
					PreparedStatement pst = con.prepareStatement(ASIENTOS_LIBRES_EN_FILA);){
					pst.setString(1, tribuna);
					pst.setString(2, seccion);
					pst.setInt(3,i);	//fila
					ResultSet rs = pst.executeQuery();
					printResultSet(rs);
					int asientosDisponibles = maxAsientosFila - rs.getInt(1);
					if(asientosDisponibles >= asientos) {
						fila = i;
						asientoInicial = rs.getInt(1) + 1;
						asientoFinal = asientoInicial + asientos - 1;
						return new PedidoEntradas(tribuna,seccion,fila,asientos,asientoInicial,asientoFinal);
						
					}
				} catch (SQLException e) {
					e.printStackTrace();
			}
		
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
	}
	

}
	

