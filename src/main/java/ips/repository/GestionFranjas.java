
package ips.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import ips.util.Database;

public class GestionFranjas {
	public static final String JUGADORES_DE_UN_ENTRENADOR = "SELECT e.dni, e.nombre, e.apellido, e.fecha_nacimiento, e.salario FROM Empleados e JOIN Es_Jugador ej ON e.dni = ej.id_jugador JOIN Equipos eq ON ej.id_equipo = eq.id_equipo WHERE eq.id_primer_entrenador = ? OR eq.id_segundo_entrenador = ?";

	private static final String HORARIO_DE_JUGADOR = "SELECT h.h_inicio, h.h_fin " +
            "FROM Empleados e " +
            "JOIN Asignacion_Empleados ae ON e.dni = ae.empleado_id " +
            "JOIN Horarios h ON ae.horario_id = h.id " +
            "WHERE e.dni = ? AND h.fecha = ?";


	private static final String INSERTAR_NUEVA_FRANJA_HORARIOS = "INSERT INTO horarios(h_inicio,h_fin,fecha) values (?,?,?)";

	private static final String ASIGNAR_NUEVA_FRANJA = "INSERT INTO Asignacion_empleados(empleado_id,horario_id,tipo_reserva) values (?,?,'ENTREVISTA')";
	
	private static final String ASIGNAR_NUEVA_ENTREVISTA = "INSERT INTO ENTREVISTAS(id,empleado_id,horario_id,tipo_reserva) values (?,?,'ENTREVISTA')";

	private static final String TABLA_MOSTRAR = "SELECT * FROM ASIGNACION_EMPLEADOS"; //"select * from horarios";

	private static final String TABLA_MOSTRAR2 = "SELECT * FROM Horarios";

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
			currentError = "No hay entrenador seleccionado.";
			return false;
		}
		if(selectedJugadorDni == null) {
			currentError = "No hay jugador seleccionado.";
			return false;
		}
		
		if(dia == null) {
			currentError = "Dia invalido";
			return false;
		}
		
		if(horaInicio == null) {
			currentError = "Hora inicial invalida";
			return false;
		}
		
		if(horaFinal == null) {
			currentError = "Hora final invalida";
			return false;
		}
		
		return (comprobarEntrenamientosyPartidos(dia,horaInicio,horaFinal) && comprobarFranjas(dia));
	}

	private boolean comprobarEntrenamientosyPartidos(Date dia, Date horaInicio, Date horaFinal) {
		String[] horarioOcupado = getHorarioDeJugadorPorFecha(selectedJugadorDni, dia);
		for (String string : horarioOcupado) {
			System.out.println(string);
		}
		if(horarioOcupado == null) {
			return true; 
		}
		currentError = "Existe un entrenamiento o partido coincidente";
		return false;
	}

	private boolean comprobarFranjas(Date dia) {
		
		currentError = "Existe otra franja para entrevistas a ese jugador ese dia.";
		return false;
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
	
	public String[] getHorarioDeJugadorPorFecha(String jugadorDNI, Date fecha) {
	    try (Connection con = db.getConnection()){
	         PreparedStatement pst = con.prepareStatement(HORARIO_DE_JUGADOR);
	        String fechaFormateada = formatter.format(fecha);
	        System.out.println(fechaFormateada);
	        pst.setString(1, jugadorDNI); 
	        pst.setString(2, fechaFormateada);          
	        ResultSet rs = pst.executeQuery();
	        rs.next();
	        String hInicio = rs.getString(1);
            String hFin = rs.getString(2);
            
	        String[] result = new String[2];
            result[0] = hInicio;
            result[1] = hFin;
            return result;
	    } catch (SQLException e) {
	        System.out.println("ERROR al acceder a la base de datos");
	        e.printStackTrace();
	    }
	    return null;
	}

	public void nuevaFranja(Date fecha, Date hora_inicio, Date hora_fin) {
		try (Connection con = db.getConnection()){
	        PreparedStatement pst = con.prepareStatement(INSERTAR_NUEVA_FRANJA_HORARIOS);//INSERT INTO horarios(h_inicio,h_fin,fecha) values (?,?,?)
	        String fechaF = formatter.format(fecha);
	     
	        String h_inicio = formatHora.format(hora_inicio);	
	        String h_final = formatHora.format(hora_fin);
	        
	        pst.setString(1, fechaF);
	        pst.setString(2, h_inicio);
	        pst.setString(3, h_final);
	               
	        pst.executeQuery();
	        
	
	    } catch (SQLException e) {
	        System.out.println("ERROR al acceder a la base de datos");
	        e.printStackTrace();
	    }
		
		try (Connection con = db.getConnection()){
	        PreparedStatement pst = con.prepareStatement(ASIGNAR_NUEVA_FRANJA);
	   
	               
	        pst.executeQuery();
	        
	
	    } catch (SQLException e) {
	        System.out.println("ERROR al acceder a la base de datos");
	        e.printStackTrace();
	    }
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

	public List<String[]> getEntrevistasNoAsignadas() {
	        
	    
	    try (Connection con = db.getConnection(); PreparedStatement pst = con.prepareStatement(JUGADORES_CON_FRANJAS);) {
	        ResultSet rs = pst.executeQuery();
	        List<String[]> result = new ArrayList<>();
	        
	        while (rs.next()) {
	            String dni = rs.getString(1);
	            String nombre = rs.getString(2);
	            String apellido = rs.getString(3);
	            String fecha = rs.getString(4);
	            String horaInicio = rs.getString(5);
	            String horaFin = rs.getString(6);
	            
	            String[] item = new String[6];
	            item[0] = dni;
	            item[1] = nombre;
	            item[2] = apellido;
	            item[3] = fecha;
	            item[4] = horaInicio;
	            item[5] = horaFin;
	            
	            result.add(item);
	        }
	        return result;
	    } catch (SQLException e) {
	        System.out.println("ERROR al acceder a la base de datos");
	        e.printStackTrace();
	    }
	    return null;
	}
}
