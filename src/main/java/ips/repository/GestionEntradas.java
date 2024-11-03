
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
import java.util.HashMap;
import java.util.Map;

import ips.model.PedidoEntradas;
import ips.service.FacturaService;
import ips.util.Database;
import ips.util.Util;

public class GestionEntradas {
	private static Database db = new Database();

	private final String[] tribunas = new String[] {"A","B","C","D"};
	private final String[] secciones = new String[] {"A","B","C","D","E","F"};
	private final int maxFilas = 10;
	private final int maxAsientosFila = 15;
	SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");

	public static final int PRECIO_UNIDAD = 30; 
	private static final float DESCUENTO_EDAD = 0.33f;
	
	public static final String ASIENTO_ENTRADA = "E";
	public static final String ASIENTO_ABONO = "A";
	public static final String ASIENTO_VACIO = "V";
	


	private static final String ASIENTOS_LIBRES_EN_FILA = "Select sum(asientos) from entradas where tribuna = ? and seccion = ? and fila = ? and id_partido = ?";
	
	private static final String ASIENTOS_LIBRES_EN_FILA_ABONOS = "Select count(*) from abonos where tribuna = ? and seccion = ? and fila = ? ";

	private static final String GUARDAR_ASIENTOS = "INSERT INTO Entradas (tribuna,seccion,fila,asientos,asientoInicial,asientoFinal,precio,id_partido) values (?,?,?,?,?,?,?,?)";

	private static final String GUARDAR_FACTURA = "INSERT INTO Facturas (id,importe,fecha_venta,concepto) values (?,?,?,'ENTRADA')";

	private static final String TABLA_MOSTRAR = "Select * from entradas";

	private static final String TABLA_MOSTRAR2 = "Select * from abonos";
	
	private static final String INSERT_USUARIO = "INSERT INTO Usuarios (dni, nombre, apellido, telefono, direccion, fecha_nacimiento) VALUES (?, ?, ?, ?, ?, ?)";
	private static final String INSERT_ABONO = "INSERT INTO Abonos (id_usuario, tribuna, seccion, fila, asientoNumero, precio) VALUES (?, ?, ?, ?, ?, ?)";

	private int currentFila;
	private int currentAsiento;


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

	public boolean compra(String tribuna, String seccion, int asientos, int id_partido) {
		PedidoEntradas pedido = getFila(tribuna,seccion,asientos,id_partido);
		if(pedido == null) {
			return false;
		}
		guardarPedido(pedido);
		guardarFactura(pedido);
		//mostrarTabla();
		return true;

	}

	private void guardarPedido(PedidoEntradas pedido) {
		if (pedido.isFull()) {
			try(Connection con = db.getConnection();
					PreparedStatement pst = con.prepareStatement(GUARDAR_ASIENTOS);){ //INSERT INTO Entradas (tribuna,seccion,fila,asientos,asientoInicial,asientoFinal,precio,id_partido) values (?,?,?,?,?,?,?,?)

				pst.setString(1, pedido.getTribuna());
				pst.setString(2, pedido.getSeccion());
				pst.setInt(3, pedido.getFila());
				pst.setInt(4, pedido.getAsientos());
				pst.setInt(5, pedido.getAsientoInicial());
				pst.setInt(6, pedido.getAsientoFinal());
				pst.setInt(7, pedido.getPrecio());
				pst.setInt(8, pedido.getPartido());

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





	private PedidoEntradas getFila(String tribuna, String seccion, int asientos, int id_partido) {
		int fila = -1;
		int asientoInicial = -1;
		int asientoFinal = -1;

		try (Connection con = db.getConnection()) {
			for (int i = 1; i <= maxFilas; i++) {
				// Consulta de los asientos ocupados por entradas
				PreparedStatement pst = con.prepareStatement(ASIENTOS_LIBRES_EN_FILA);
				pst.setString(1, tribuna);
				pst.setString(2, seccion);
				pst.setInt(3, i); // fila
				pst.setInt(4, id_partido);
				ResultSet rs = pst.executeQuery();
				
				int asientosOcupados = 0;
				if (rs.next()) {
					asientosOcupados = rs.getInt(1); // Obtener la suma de asientos ocupados por entradas
				}
				
				rs.close();
				pst.close();

				// Consulta de los asientos ocupados por abonos
				PreparedStatement pstAbonos = con.prepareStatement(ASIENTOS_LIBRES_EN_FILA_ABONOS);
				pstAbonos.setString(1, tribuna);
				pstAbonos.setString(2, seccion);
				pstAbonos.setInt(3, i); // fila
				ResultSet rsAbonos = pstAbonos.executeQuery();

				if (rsAbonos.next()) {
					asientosOcupados += rsAbonos.getInt(1); // Sumar asientos ocupados por abonados
				}

				rsAbonos.close();
				pstAbonos.close();

				// Calcular asientos disponibles en la fila
				int asientosDisponibles = maxAsientosFila - asientosOcupados;

				if (asientosDisponibles >= asientos) {
					fila = i;
					asientoInicial = asientosOcupados + 1;
					asientoFinal = asientoInicial + asientos - 1;
					return new PedidoEntradas(tribuna, seccion, fila, asientos, asientoInicial, asientoFinal, id_partido);
				}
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

	public String[][] generarMatrizAsientosSeccion(String tribuna,String seccion,int id_partido){
		String[][] res = new String[maxFilas][maxAsientosFila]; //False = libre true = ocupado
		try (Connection con = db.getConnection()) {
			String query = "select * from entradas where tribuna = ? and seccion = ? and id_partido = ?";
			String queryAbonados = "select * from abonos where tribuna = ? and seccion = ?";
			PreparedStatement pst = con.prepareStatement(query);
			pst.setString(1, tribuna);
			pst.setString(2, seccion);
			pst.setInt(3, id_partido);
			ResultSet rs = pst.executeQuery();
			while (rs.next()) {
				int fila = rs.getInt("fila") - 1;
				int asientoI = rs.getInt("asientoInicial") - 1;
				int asientoF = rs.getInt("asientoFinal") - 1;
				
				for(int i = asientoI;i <=asientoF;i++) {
					res[fila][i] = ASIENTO_ENTRADA;
				}
			}
			
			PreparedStatement pst2 = con.prepareStatement(queryAbonados);
			pst2.setString(1, tribuna);
			pst2.setString(2, seccion);
			ResultSet rs2 = pst2.executeQuery();
			while (rs2.next()) {
				int fila = rs2.getInt("fila");
				int asiento = rs2.getInt("asientoNumero");
				mostrarTabla();
				res[fila][asiento] = ASIENTO_ABONO;
				
			}
			for(int i = 0;i<res.length;i++) {
				for(int j = 0;j<res[0].length;j++) {
					if(res[i][j] == null) {
						res[i][j] = ASIENTO_VACIO;
					}
				}
			}
						
			
			rs.close();
			pst.close();
			
			rs2.close();
			pst2.close();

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
	
	public void comprarNuevoAbono(String selectedDni, String nombre, String apellidos, String telefono,
			String direccion, Date fechaNacimiento, String tribuna, String seccion, double precio) {
		if(checkData(selectedDni,nombre,apellidos,telefono,direccion,fechaNacimiento,tribuna,seccion,precio)) {
			creaUsuario(selectedDni,nombre,apellidos,telefono,direccion,fechaNacimiento);
			compraAbono(selectedDni,tribuna,seccion,precio);
			facturaAbono();
		}
		
	}

	private void creaUsuario(String dni, String nombre, String apellidos, String telefono, String direccion,
			Date fechaNacimiento) {
		try (Connection con = db.getConnection();
			 PreparedStatement pst = con.prepareStatement(INSERT_USUARIO)) {
			pst.setString(1, dni);
			pst.setString(2, nombre);
			pst.setString(3, apellidos);
			pst.setString(4, telefono);
			pst.setString(5, direccion);
			pst.setDate(6, new java.sql.Date(fechaNacimiento.getTime()));
			pst.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	private void compraAbono(String dni, String tribuna, String seccion, double precio) {
		calcularFilaYAsiento();
		int id = getUsuarioIdPorDni(dni);
		try (Connection con = db.getConnection();
			 PreparedStatement pst = con.prepareStatement(INSERT_ABONO)) {
			pst.setInt(1, id);
			pst.setString(2, tribuna);
			pst.setString(3, seccion);
			pst.setInt(4, currentFila); 
			pst.setInt(5, currentAsiento); 
			pst.setDouble(6, precio);
			pst.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	private Integer getUsuarioIdPorDni(String dni) {
		try (Connection con = db.getConnection();
			 PreparedStatement pst = con.prepareStatement("SELECT id FROM Usuarios WHERE dni = ?")) {
			pst.setString(1, dni);
			ResultSet rs = pst.executeQuery();
			if (rs.next()) {
				return rs.getInt("id");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null; 
	}
	private void calcularFilaYAsiento() {
//		try (Connection con = db.getConnection()){
//				PreparedStatement pst = con.prepareStatement(ASIENTOS_LIBRES_EN_FILA);
//				pst.setString(1, tribuna);
//				pst.setString(2, seccion);
//				pst.setInt(3, i); // fila
//				pst.setInt(4, id_partido);
//				ResultSet rs = pst.executeQuery();
//				
//				int asientosOcupados = 0;
//				if (rs.next()) {
//					asientosOcupados = rs.getInt(1); // Obtener la suma de asientos ocupados por entradas
//				}
//				
//				rs.close();
//				pst.close();
//
//				// Consulta de los asientos ocupados por abonos
//				PreparedStatement pstAbonos = con.prepareStatement(ASIENTOS_LIBRES_EN_FILA_ABONOS);
//				pstAbonos.setString(1, tribuna);
//				pstAbonos.setString(2, seccion);
//				pstAbonos.setInt(3, i); // fila
//				ResultSet rsAbonos = pstAbonos.executeQuery();
//
//				if (rsAbonos.next()) {
//					asientosOcupados += rsAbonos.getInt(1); // Sumar asientos ocupados por abonados
//				}
//
//				rsAbonos.close();
//				pstAbonos.close();
//			} catch (SQLException e) {
//				e.printStackTrace();
//			}
	}
	

	private void facturaAbono() {
		// TODO Auto-generated method stub
		
	}
		

	private boolean checkData(String dni,String nombre, String apellidos, String telefono, String direccion, Date fechaNacimiento,
			String tribuna, String seccion, double precio) {
		if (Util.vacioOBlanco(nombre) || Util.vacioOBlanco(dni) || Util.vacioOBlanco(apellidos) || Util.vacioOBlanco(telefono) ||
				Util.vacioOBlanco(direccion) || Util.vacioOBlanco(tribuna) || Util.vacioOBlanco(seccion)) {
			return false;
		}

		if (fechaNacimiento == null) {
			return false;
		}

		if (precio <= 0) {
			return false;
		}

		return true;
	}
		public Map<String, Integer> getPartidos() {
			Map<String, Integer> partidosMap = new HashMap<>();
			String partidos = "SELECT p.id, eLocal.nombre AS nombre_equipo_local, "
					+ "p.nombre_equipo_visitante, h.fecha, h.h_inicio, h.h_fin FROM Partidos p JOIN Equipos eLocal ON p.id_equipo_local = eLocal.id_equipo "
					+ "JOIN Horarios h ON p.id_horario = h.id";
			try (Connection con = db.getConnection();
					Statement st = con.createStatement();
					ResultSet rs = st.executeQuery(partidos)) {

				while (rs.next()) {
					int idPartido = rs.getInt("id");
					String nombreEquipoLocal = rs.getString("nombre_equipo_local");
					String nombreEquipoVisitante = rs.getString("nombre_equipo_visitante");
					String fecha = rs.getString("fecha");
					String horaInicio = rs.getString("h_inicio");
					String horaFin = rs.getString("h_fin");

					String clave = String.format("%s - %s - %s %s-%s", 
							nombreEquipoLocal, nombreEquipoVisitante, 
							fecha, horaInicio, horaFin);
					System.out.println(clave);
					partidosMap.put(clave, idPartido);
				}
			} catch (SQLException e) {
				e.printStackTrace();
			}

			return partidosMap;
		}

		


	}




