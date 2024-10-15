
package ips.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import ips.util.Database;

public class GestionFranjas {
	private static final String JUGADORES_DE_UN_ENTRENADOR = "SELECT e.dni, e.nombre, e.apellido, e.fecha_nacimiento, e.salario FROM Empleados e JOIN Es_Jugador ej ON e.dni = ej.id_jugador JOIN Equipos eq ON ej.id_equipo = eq.id_equipo WHERE eq.id_primer_entrenador = ? OR eq.id_segundo_entrenador = ?";

	private static final String HORARIO_DE_JUGADOR = "SELECT h.h_inicio, h.h_fin " +
			"FROM Empleados e " +
			"JOIN Asignacion_Empleados ae ON e.id = ae.empleado_id " +
			"JOIN Horarios h ON ae.horario_id = h.id " +
			"WHERE e.id = ? AND h.fecha = ?";




	private static final String ASIGNAR_NUEVA_FRANJA = "INSERT INTO Asignacion_empleados(empleado_id,horario_id,tipo_reserva) values (?,?,'ENTREVISTA')";

	private static final String TABLA_MOSTRAR = "SELECT * FROM HORARIOs"; //"select * from horarios";

	private static final String TABLA_MOSTRAR2 = "SELECT * FROM ENTREVISTAS";

	private static final String JUGADORES_CON_FRANJAS = "SELECT e.dni, e.nombre, e.apellido, h.fecha, h.h_inicio, h.h_fin " +
			"FROM Entrevistas ent " +
			"JOIN Empleados e ON ent.empleado_id = e.dni " +
			"JOIN Horarios h ON ent.horario_id = h.id " +
			"WHERE ent.asignada = 0";

	private static Database db = new Database();
	SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat formatHora = new SimpleDateFormat("HH:mm");


	private String selectedEntrenadorDni;
	private String selectedEntrenadorNombre;
	private String selectedEntrenadorApellido;

	private String currentError;

	private String selectedJugadorDni;
	private String selectedJugadorNombre;
	private String selectedJugadorApellido;
	private String selectedJugadorId;

	private String currentDniEntrevista;
	private String currentFechaEntrevista;

	public void setEntrenadorDni(String dni) {
		selectedEntrenadorDni = dni;
	}

	public String getEntrenadorDni() {
		return selectedEntrenadorDni;
	}

	public String getSelectedEntrenador() {
		return selectedEntrenadorNombre + " " + selectedEntrenadorApellido + " - " + selectedEntrenadorDni;

	}

	public String getSelectedEntrenadorNombre() {
		return selectedEntrenadorNombre;
	}

	public void setSelectedEntrenadorNombre(String selectedEntrenadorNombre) {
		this.selectedEntrenadorNombre = selectedEntrenadorNombre;
		//mostrarTabla();
	}

	public String getSelectedEntrenadorApellido() {
		return selectedEntrenadorDni;
	}

	public void setSelectedEntrenadorApellido(String selectedEntrenadorApellido) {
		this.selectedEntrenadorApellido = selectedEntrenadorApellido;
	}



	public void setSelectedPlayer(String dni, String nombre, String apellido) {
		selectedJugadorDni = dni;
		selectedJugadorApellido = apellido;
		selectedJugadorNombre = nombre;

	}

	public String getCurrentError() {
		return currentError;
	}

	public boolean checkData(Date dia, Date horaInicio, Date horaFinal) {
		if(selectedEntrenadorDni == null) {
			currentError = "Entrenador no seleccionado";
			return false;
		}
		if(selectedJugadorDni == null) {
			currentError = "Jugador no seleccionado";
			return false;
		}
		if(dia == null) {
			currentError = "Dia seleccionado invalido";
			return false;
		}
		if(horaInicio == null) {
			currentError = "Hora de inicio seleccionada invalida";
			return false;
		}
		if(horaFinal == null) {
			currentError = "Hora de final seleccionada invalida";
			return false;
		}
		return (comprobarEntrenamientosyPartidos(dia,horaInicio,horaFinal) && comprobarFranjas(dia));
	}

	private boolean comprobarEntrenamientosyPartidos(Date dia, Date horaInicio, Date horaFinal) {
		//mostrarTabla();
		String[] horarioOcupado = getHorarioDeJugadorPorFecha(selectedJugadorDni, dia);
		String[] horarioFranja = new String[] {formatHora.format(horaInicio),formatHora.format(horaFinal)};
		if(horarioOcupado[0] == null || horarioOcupado[1] == null) {
			return true; // El horario de ese dia esta vacio
		}

		if(horariosSolapados(horarioOcupado, horarioFranja)) {
			currentError = "Horario coincidente con entrenamiento o partido";
			return false;
		}


		return true;
	}

	public boolean horariosSolapados(String[] horario1, String[] horario2) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
		System.out.println(horario1[0]);
		System.out.println(horario1[1]);
		System.out.println(horario2[0]);
		System.out.println(horario2[1]);
		LocalTime inicio1 = LocalTime.parse(horario1[0], formatter);
		LocalTime fin1 = LocalTime.parse(horario1[1], formatter);
		LocalTime inicio2 = LocalTime.parse(horario2[0], formatter);
		LocalTime fin2 = LocalTime.parse(horario2[1], formatter);



		System.out.println("Horario init: " + inicio1+" - " +fin1);
		System.out.println("Horario fin: " + inicio2+" - " +fin2);
		System.out.println("Solapados? " + !(fin1.isBefore(inicio2) || fin2.isBefore(inicio1)));
		return !(fin1.isBefore(inicio2) || fin2.isBefore(inicio1));
	}

	private boolean comprobarFranjas(Date dia) {
		if(!estaDiaLibre(dia)) {
			currentError = "Horario coincidente con otra franja de entrevista";
			return false;
		}
		return true;
	}



	private boolean estaDiaLibre(Date dia) {
		String[] fechasOcupadasFranjas = obtenerFechasEntrevistas(selectedJugadorDni);
		for (String fecha : fechasOcupadasFranjas) {
			if(fecha.equals(formatHora.format(dia))) {
				return false;
			}
		}
		return true;
	}

	public String[] obtenerFechasEntrevistas(String dni_empleado) {
		List<String> fechas = new ArrayList<>();

		try (Connection con = db.getConnection()) {
			PreparedStatement pstEmpleado = con.prepareStatement("SELECT id FROM Empleados WHERE dni = ?");
			pstEmpleado.setString(1, dni_empleado);
			ResultSet rsEmpleado = pstEmpleado.executeQuery();
			int empleadoId = 0;

			if (rsEmpleado.next()) {
				empleadoId = rsEmpleado.getInt("id");
			} else {
				System.out.println("No se encontró un empleado con el DNI proporcionado.");
				return new String[0]; 
			}


			PreparedStatement pst = con.prepareStatement(
					"SELECT DISTINCT h.fecha FROM Horarios h " +
							"JOIN Asignacion_Empleados ae ON h.id = ae.horario_id " +
							"JOIN Entrevistas e ON ae.horario_id = e.horario_id " +
							"WHERE ae.empleado_id = ? AND ae.tipo_reserva = 'ENTREVISTA'"
					);

			pst.setInt(1, empleadoId);
			ResultSet rs = pst.executeQuery();

			// 3. Almacenar las fechas en una lista
			while (rs.next()) {
				String fecha = rs.getString("fecha");
				fechas.add(fecha);
			}

		} catch (SQLException e) {
			System.out.println("ERROR al acceder a la base de datos");
			e.printStackTrace();
		}

		// Convertir la lista de fechas a un array y retornarlo
		return fechas.toArray(new String[0]);
	}


	public List<String[]> getJugadoresDeEntrenador(String entrenadorDNI) {

		try (Connection con = db.getConnection(); PreparedStatement pst = con.prepareStatement(JUGADORES_DE_UN_ENTRENADOR);) {
			pst.setString(1, entrenadorDNI);
			pst.setString(2, entrenadorDNI);
			ResultSet rs = pst.executeQuery();
			List<String[]> result = new ArrayList<>();
			while (rs.next()) {
				String dni = rs.getString(1);
				String nombre = rs.getString(2);
				String apellido = rs.getString(3);
				String fecha_nacimiento = rs.getString(4);
				int salario = rs.getInt(5);
				// ---------------------------------------
				String[] item = new String[5];
				item[0] = dni;
				item[1] = nombre;
				item[2] = apellido;
				item[3] = fecha_nacimiento;
				item[4] = String.valueOf(salario);
				result.add(item);
			}
			return result;
		} catch (SQLException e) {
			System.out.println("ERROR al acceder a la base de datos");
			e.printStackTrace();
		}
		return null;
	}

	public String[] getHorarioDeJugadorPorFecha(String jugadordni, Date fecha) {
		String[] result = new String[2];
		String fechaFormateada = formatter.format(fecha);

		try (Connection con = db.getConnection()) {
			String obtenerIdEmpleado = "SELECT id FROM Empleados WHERE dni = ?";
			PreparedStatement pstEmpleado = con.prepareStatement(obtenerIdEmpleado);
			pstEmpleado.setString(1, jugadordni);
			ResultSet rsEmpleado = pstEmpleado.executeQuery();
			if (rsEmpleado.next()) {
				int empleadoId = rsEmpleado.getInt(1);


				String obtenerHorarioId = "SELECT horario_id FROM Asignacion_Empleados ae "
						+ "JOIN Horarios h ON ae.horario_id = h.id "
						+ "WHERE ae.empleado_id = ? AND h.fecha = ?";
				PreparedStatement pstHorario = con.prepareStatement(obtenerHorarioId);
				pstHorario.setInt(1, empleadoId);
				pstHorario.setString(2, fechaFormateada);
				ResultSet rsHorario = pstHorario.executeQuery();

				if (rsHorario.next()) {
					int horarioId = rsHorario.getInt(1);


					String obtenerHoras = "SELECT h_inicio, h_fin FROM Horarios WHERE id = ?";
					PreparedStatement pstHoras = con.prepareStatement(obtenerHoras);
					pstHoras.setInt(1, horarioId);
					ResultSet rsHoras = pstHoras.executeQuery();

					if (rsHoras.next()) {
						result[0] = rsHoras.getString(1); 
						result[1] = rsHoras.getString(2); 
					}
				}
			}
		} catch (SQLException e) {
			System.out.println("ERROR al acceder a la base de datos");
			e.printStackTrace();
		}
		return result;
	}

	public void nuevaFranja(Date fecha, Date hora_inicio, Date hora_fin) { 
		try (Connection con = db.getConnection()) {


			String fechaF = formatter.format(fecha);
			String h_inicio = formatHora.format(hora_inicio);	
			String h_fin = formatHora.format(hora_fin);


			PreparedStatement pst = con.prepareStatement("INSERT INTO Horarios (h_inicio, h_fin, fecha) VALUES (?, ?, ?)", Statement.RETURN_GENERATED_KEYS); 
			// 
			pst.setString(1, h_inicio);
			pst.setString(2, h_fin);
			pst.setString(3, fechaF);
			pst.executeUpdate();


			ResultSet rs = pst.getGeneratedKeys();
			int horarioId = 0;
			if (rs.next()) {
				horarioId = rs.getInt(1);
			}


			PreparedStatement pstEmpleado = con.prepareStatement("SELECT id FROM Empleados WHERE dni = ?");
			pstEmpleado.setString(1, selectedJugadorDni);
			ResultSet rsEmpleado = pstEmpleado.executeQuery();
			int empleadoId = 0;
			if (rsEmpleado.next()) {
				empleadoId = rsEmpleado.getInt("id");
			}


			PreparedStatement pstAsignacion = con.prepareStatement(ASIGNAR_NUEVA_FRANJA);

			pstAsignacion.setInt(1, empleadoId);
			pstAsignacion.setInt(2, horarioId);
			pstAsignacion.executeUpdate();

			PreparedStatement pstEntrevista = con.prepareStatement("INSERT INTO Entrevistas (empleado_id, horario_id) VALUES (?, ?)");
			pstEntrevista.setInt(1, empleadoId);
			pstEntrevista.setInt(2, horarioId);
			pstEntrevista.executeUpdate();

		} catch (SQLException e) {
			System.out.println("ERROR al acceder a la base de datos");
			e.printStackTrace();
		}
		//mostrarTabla();
	}
	public void mostrarTabla() {
		try(Connection con = db.getConnection()){
			Statement st = con.createStatement();
			ResultSet rs = st.executeQuery(TABLA_MOSTRAR2);
			printResultSet(rs);

		} catch (SQLException e) {
			e.printStackTrace();
		}

		try(Connection con = db.getConnection()){
			Statement st = con.createStatement();
			ResultSet rs = st.executeQuery(TABLA_MOSTRAR);
			printResultSet(rs);


		} catch (SQLException e) {
			e.printStackTrace();
		}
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

	public List<String[]> obtenerEntrevistasNoAsignadas() {
		List<String[]> entrevistasList = new ArrayList<>();

		try (Connection con = db.getConnection()) {
			// Consulta SQL para obtener todas las entrevistas no asignadas
			String query = "SELECT e.dni, e.nombre, e.apellido, h.fecha, h.h_inicio, h.h_fin " +
					"FROM Entrevistas ent " +
					"JOIN Empleados e ON ent.empleado_id = e.id " +
					"JOIN Horarios h ON ent.horario_id = h.id " +
					"WHERE ent.asignada = 0";

			PreparedStatement pst = con.prepareStatement(query);
			ResultSet rs = pst.executeQuery();

			// Recorrer los resultados de la consulta y almacenarlos en la lista
			while (rs.next()) {
				String dni = rs.getString("dni");
				String nombre = rs.getString("nombre");
				String apellido = rs.getString("apellido");
				String fecha = rs.getString("fecha");
				String horaInicio = rs.getString("h_inicio");
				String horaFin = rs.getString("h_fin");

				// Crear un array de String con los valores y añadirlo a la lista
				String[] entrevistaInfo = {dni, nombre, apellido, fecha, horaInicio, horaFin};
				entrevistasList.add(entrevistaInfo);
			}

		} catch (SQLException e) {
			System.out.println("ERROR al acceder a la base de datos");
			e.printStackTrace();
		}
		
		return entrevistasList;
		
	}

	public void setEntrevistaCurrent(String dniJugadorEntrevista, String fecha) {
		currentDniEntrevista = dniJugadorEntrevista;
		currentFechaEntrevista = fecha;

	}

	public void asignarEntrevista(String nuevoMedio) {
	    String empleadoId;
	    int horarioId;

	    // Paso 1: Obtener el id del empleado basado en el dni
	    try (Connection con = db.getConnection()) {
	        String empleadoQuery = "SELECT id FROM Empleados WHERE dni = ?";
	        
	        PreparedStatement empleadoPst = con.prepareStatement(empleadoQuery);
	        empleadoPst.setString(1, currentDniEntrevista);  
	        ResultSet empleadoRs = empleadoPst.executeQuery();

	        if (empleadoRs.next()) {
	            empleadoId = String.valueOf(empleadoRs.getInt("id"));
	        } else {
	            System.out.println("No se encontró el empleado con el DNI especificado.");
	            return;  
	        }

	    } catch (SQLException e) {
	        System.out.println("ERROR al acceder a la base de datos al obtener el id del empleado");
	        e.printStackTrace();
	        return;  
	    }

	   
	    try (Connection con = db.getConnection()) {
	        String horarioQuery = "SELECT h.id FROM Horarios h " +
	                              "JOIN Asignacion_Empleados ae ON h.id = ae.horario_id " +
	                              "WHERE ae.empleado_id = ? AND h.fecha = ?";

	        PreparedStatement horarioPst = con.prepareStatement(horarioQuery);
	        horarioPst.setString(1, empleadoId);  
	        horarioPst.setString(2, currentFechaEntrevista); 
	        ResultSet horarioRs = horarioPst.executeQuery();

	        if (horarioRs.next()) {
	            horarioId = horarioRs.getInt("id");
	        } else {
	            System.out.println("No se encontró un horario asignado para el empleado en la fecha especificada.");
	            return;  
	        }

	    } catch (SQLException e) {
	        System.out.println("ERROR al acceder a la base de datos al obtener el horario");
	        e.printStackTrace();
	        return; 
	    }

	    // Paso 3: Actualizar la entrevista
	    try (Connection con = db.getConnection()) {
	        String updateQuery = "UPDATE Entrevistas " +
	                             "SET asignada = 1, medio_de_comunicacion = ? " +
	                             "WHERE empleado_id = ? AND horario_id = ?";
	        
	        PreparedStatement updatePst = con.prepareStatement(updateQuery);
	        updatePst.setString(1, nuevoMedio);  // Establecer el nuevo medio de comunicación
	        updatePst.setString(2, empleadoId);  // Establecer el dni del empleado
	        updatePst.setInt(3, horarioId);  // Usar el horario_id obtenido

	        int filasActualizadas = updatePst.executeUpdate();

	    } catch (SQLException e) {
	        System.out.println("ERROR al acceder a la base de datos al actualizar la entrevista");
	        e.printStackTrace();
	    }
	}
}
