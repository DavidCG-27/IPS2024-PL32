
package ips.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import ips.util.Database;

public class GestionEquipos {

	private static Database db = new Database();

	/**
	 * Solicita la lista de empleados que sean entrenadores, como forma de
	 * ofrecerlos como opcion a ser el primer o segundo entrenador del equipo.
	 * 
	 * @return
	 */
	public String[] getEntrenadores() {
		try (Connection con = db.getConnection(); Statement st = con.createStatement()) {

			ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM Empleados WHERE posicion = 'Entrenador'");
			rs.next();
			int count = rs.getInt(1);
			rs.close();

			String[] result = new String[count];

			rs = st.executeQuery("SELECT * FROM Empleados WHERE posicion = 'Entrenador'");
			int index = 0;
			while (rs.next()) {
				String dni = rs.getString(1);
				String nombre = rs.getString(2);
				String apellido = rs.getString(3);
				result[index] = nombre + " " + apellido + "-" + dni;
				index++;
			}
			rs.close();
			return result;
		} catch (SQLException e) {
			System.out.println("ERROR al acceder a la base de datos");
			e.printStackTrace();
			return new String[0];
		}
	}

	/**
	 * Devuelve los jugadores de la edad requerida en forma de lista de String, para
	 * poder usarlo en la tabla de jugadores en la opcion de añadir equipos.
	 * 
	 * @return
	 */
	public List<String[]> getJugadores(int edadMin, int edadMax) {
		String sentencia = "SELECT * FROM Empleados WHERE posicion = 'Jugador' AND " +
                "DATE(substr(fecha_nacimiento, 7, 4) || '-' || substr(fecha_nacimiento, 4, 2) || '-' || substr(fecha_nacimiento, 1, 2)) " +
                "BETWEEN DATE('now', '-' || ? || ' years') AND DATE('now', '-' || ? || ' years');";
		try (Connection con = db.getConnection(); PreparedStatement pst = con.prepareStatement(sentencia);) {
			pst.setInt(1, edadMax);
			pst.setInt(2, edadMin);
			ResultSet rs = pst.executeQuery();
			List<String[]> result = new ArrayList<>();
			while (rs.next()) {
				String dni = rs.getString(1);
				String nombre = rs.getString(2); 
				String apellido = rs.getString(3);
				String fecha_nacimiento = (rs.getString(5));
				int salario = rs.getInt(7);
				// ---------------------------------------
				String[] item = new String[5];
				item[0] = dni;
				item[1] = nombre;
				item[2] = apellido;
				item[3] = (fecha_nacimiento);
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

	/**
	 * Registra el equipo en la base de datos.
	 * @param id
	 * @param nombre
	 * @param profesional
	 * @param categoria
	 * @param primer
	 * @param segundo
	 * @return
	 */
	public boolean registrarEquipo(String id, String nombre, boolean profesional, String categoria, String primer, String segundo) {
	    String sentencia = "INSERT INTO Equipos (id_equipo, nombre, es_profesional, es_primer_equipo, categoria, id_primer_entrenador, id_segundo_entrenador) VALUES (?, ?, ?, ?, ?, ?, ?)";
	    try (Connection con = db.getConnection(); PreparedStatement pst = con.prepareStatement(sentencia)) {
	        // METEMOS LOS DATOS
	        pst.setString(1, id);
	        pst.setString(2, nombre);
	        pst.setBoolean(3, profesional);

	        if (profesional) {
	            pst.setBoolean(4, "Primer Equipo".equals(categoria));
	            pst.setString(5, null);
	        } else {
	            pst.setBoolean(4, false);
	            pst.setString(5, categoria);
	        }

	        String idPrimerEntrenador = primer.split("-")[1];
	        String idSegundoEntrenador = segundo.split("-")[1];

	        pst.setString(6, idPrimerEntrenador);
	        pst.setString(7, idSegundoEntrenador);
	        
	        // EJECUTAMOS Y COMPROBAMOS
	        int filasAfectadas = pst.executeUpdate();
	        return filasAfectadas > 0;
	    } catch (SQLException e) {
	        System.out.println("ERROR al acceder a la base de datos");
	        e.printStackTrace();
	        return false;
	    }
	}


	/**
	 * Añade a los jugadores a la base de datos
	 * @param datosJugadores
	 * @param idEquipo
	 * @return
	 */
	public boolean registrarJugadores(List<String> idJugadores, String idEquipo) {
		 String sentencia = "INSERT INTO Es_Jugador (id_jugador, id_equipo) VALUES (?, ?)";
		    try (Connection con = db.getConnection(); PreparedStatement pst = con.prepareStatement(sentencia)) {
		    	pst.setString(2,idEquipo);
		    	int total = idJugadores.size();
		    	int anadidos = 0;
		    	for(String id : idJugadores) {
		    		pst.setString(1,id);
		    		int filasAfectadas = pst.executeUpdate();
		    		if(filasAfectadas>0) {
		    			anadidos++;
		    		}
		    	}
		        return total==anadidos;
		    } catch (SQLException e) {
		        System.out.println("ERROR al acceder a la base de datos");
		        e.printStackTrace();
		        return false;
		    }
	}

}
