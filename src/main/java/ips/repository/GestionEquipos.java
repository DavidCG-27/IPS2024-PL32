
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
	public List<String[]> getEntrenadores() {
		try (Connection con = db.getConnection(); Statement st = con.createStatement()) {
			List<String[]> result = new ArrayList<>();
			ResultSet rs = st.executeQuery("SELECT * FROM Empleados WHERE posicion = 'Entrenador'");
			while (rs.next()) {
				String dni = rs.getString(1);
				String nombre = rs.getString(2);
				String apellido = rs.getString(3);
				rs.getString(5);
				int salario = rs.getInt(7);
				// ---------------------------------------
				String[] item = new String[4];
				item[0] = dni;
				item[1] = nombre;
				item[2] = apellido;
				item[3] = String.valueOf(salario);
				result.add(item);
			}
			rs.close();
			return result;
		} catch (SQLException e) {
			System.out.println("ERROR al acceder a la base de datos");
			e.printStackTrace();
			return new ArrayList<>();
		}
	}

	/**
	 * Devuelve los jugadores de la edad requerida en forma de lista de String, para
	 * poder usarlo en la tabla de jugadores en la opcion de añadir equipos.
	 * 
	 * @return
	 */
	public List<String[]> getJugadores(int edadMin, int edadMax) {
		String sentencia = "SELECT * FROM Empleados WHERE posicion = 'Jugador' AND "
				+ "DATE(substr(fecha_nacimiento, 7, 4) || '-' || substr(fecha_nacimiento, 4, 2) || '-' || substr(fecha_nacimiento, 1, 2)) "
				+ "BETWEEN DATE('now', '-' || ? || ' years') AND DATE('now', '-' || ? || ' years');";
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
	 * Registra el equipo y añade a los jugadores a la base de datos.
	 * 
	 * @param id
	 * @param nombre
	 * @param profesional
	 * @param categoria
	 * @param primer
	 * @param segundo
	 * @param idJugadores
	 * @return true si el registro fue exitoso, false en caso contrario
	 */
	public boolean registrarEquipoYJugadores(String id, String nombre, boolean profesional, String categoria,
			String primer, String segundo, List<String> idJugadores) {
		Connection con = null;
		boolean exito = false;
		String sentenciaEquipo = "INSERT INTO Equipos (id_equipo, nombre, es_profesional, es_primer_equipo, categoria, id_primer_entrenador, id_segundo_entrenador) VALUES (?, ?, ?, ?, ?, ?, ?)";
		String sentenciaJugadores = "INSERT INTO Es_Jugador (id_jugador, id_equipo) VALUES (?, ?)";

		try {
			con = db.getConnection();
			con.setAutoCommit(false); // ESTO LO SAQUE DE RI PARA MANEJAR DOBLE TRANSACCION

			// REGISTRAR EQUIPO
			try (PreparedStatement pstEquipo = con.prepareStatement(sentenciaEquipo)) {
				// METEMOS LOS DATOS
				pstEquipo.setString(1, id);
				pstEquipo.setString(2, nombre);
				pstEquipo.setBoolean(3, profesional);

				if (profesional) {
					pstEquipo.setBoolean(4, "Primer Equipo".equals(categoria));
					pstEquipo.setString(5, null);
				} else {
					pstEquipo.setBoolean(4, false);
					pstEquipo.setString(5, categoria);
				}

				String idPrimerEntrenador = primer.split("-")[0];
				String idSegundoEntrenador = segundo.split("-")[0];
				pstEquipo.setString(6, idPrimerEntrenador);
				pstEquipo.setString(7, idSegundoEntrenador);

				// EJECUTAMOS Y COMPROBAMOS, SI VA PROSEGUIMOS CON LA SIGUIENTE TRANSACCION
				int filasAfectadasEquipo = pstEquipo.executeUpdate();
				if (filasAfectadasEquipo > 0) {
					// REGISTRAMOS AHORA LOS JUGADORES
					try (PreparedStatement pstJugadores = con.prepareStatement(sentenciaJugadores)) {
						pstJugadores.setString(2, id);
						int total = idJugadores.size();
						int anadidos = 0;
						for (String idJugador : idJugadores) {
							pstJugadores.setString(1, idJugador);
							int filasAfectadasJugador = pstJugadores.executeUpdate();
							if (filasAfectadasJugador > 0) {
								anadidos++;
							}
						}
						// SI ESTO ES TRUE, FUNCIONO
						if (total == anadidos) {
							exito = true;
						}
					}
				}
			}

			if (exito) {
				con.commit();
			} else {
				con.rollback(); 
			}
		} catch (SQLException e) {
			System.out.println("ERROR al acceder a la base de datos");
			e.printStackTrace();
			try {
				if (con != null) {
					con.rollback(); 
				}
			} catch (SQLException rollbackEx) {
				rollbackEx.printStackTrace();
			}
		} finally {
			if (con != null) {
				try {
					con.close();
				} catch (SQLException closeEx) {
					closeEx.printStackTrace();
				}
			}
		}
		mostrarEquipos();
		mostrarJugadores();
		return exito;
	}

	public void mostrarEquipos() {
		String sentencia = "SELECT * FROM Equipos";
		try (Connection con = db.getConnection();
				PreparedStatement pst = con.prepareStatement(sentencia);
				ResultSet rs = pst.executeQuery()) {

			// Imprimir encabezados
			System.out.printf("%-15s %-30s %-15s %-15s %-20s %-25s %-25s%n", "ID Equipo", "Nombre", "Es Profesional",
					"Es Primer Equipo", "Categoria", "ID Primer Entrenador", "ID Segundo Entrenador");
			System.out.println(
					"----------------------------------------------------------------------------------------------------------");

			// Iterar sobre los resultados
			while (rs.next()) {
				String idEquipo = rs.getString("id_equipo");
				String nombre = rs.getString("nombre");
				boolean esProfesional = rs.getInt("es_profesional") == 1;
				boolean esPrimerEquipo = rs.getInt("es_primer_equipo") == 1;
				String categoria = rs.getString("categoria");
				String idPrimerEntrenador = rs.getString("id_primer_entrenador");
				String idSegundoEntrenador = rs.getString("id_segundo_entrenador");

				// Imprimir los datos de cada equipo
				System.out.printf("%-15s %-30s %-15s %-15s %-20s %-25s %-25s%n", idEquipo, nombre, esProfesional,
						esPrimerEquipo, categoria, idPrimerEntrenador, idSegundoEntrenador);
			}
		} catch (SQLException e) {
			System.out.println("ERROR al acceder a la base de datos");
			e.printStackTrace();
		}
	}

	public void mostrarJugadores() {
		String sentencia = "SELECT * FROM Es_Jugador";
		try (Connection con = db.getConnection();
				PreparedStatement pst = con.prepareStatement(sentencia);
				ResultSet rs = pst.executeQuery()) {

			// Imprimir encabezados
			System.out.printf("%-15s %-15s%n", "ID Jugador", "ID Equipo");
			System.out.println("---------------------------------");

			// Iterar sobre los resultados
			while (rs.next()) {
				String idJugador = rs.getString("id_jugador");
				String idEquipo = rs.getString("id_equipo");

				// Imprimir los datos de cada jugador
				System.out.printf("%-15s %-15s%n", idJugador, idEquipo);
			}
		} catch (SQLException e) {
			System.out.println("ERROR al acceder a la base de datos");
			e.printStackTrace();
		}
	}

}
