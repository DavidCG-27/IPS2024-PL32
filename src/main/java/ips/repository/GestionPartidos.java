package ips.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import ips.util.Database;
import ips.util.Util;

public class GestionPartidos {
	
	private String asignaPartido = "INSERT INTO Partidos (nombre_equipo_visitante, id_equipo_local, id_horario,es_importante) VALUES (?, ?, ?, ?)";
	private String asignaHorario = "INSERT INTO Horarios (h_inicio, h_fin, fecha) VALUES (?, ?, ?)";
	private String deleteFranjas = "DELETE FROM Entrevistas "
            + "WHERE empleado_id IN (SELECT ej.id_jugador FROM Es_Jugador ej WHERE ej.id_equipo = ?) "
            + "AND horario_id IN (SELECT h.id FROM Horarios h WHERE h.fecha = ? "
            + "AND ((h.h_inicio < ? AND h.h_fin > ?) OR (h.h_inicio >= ? AND h.h_inicio < ?)))";		
	private String deleteEntrenamientos = "DELETE FROM Asignacion_Instalacion "
            + "WHERE equipo_id = ? "
            + "AND horario_id IN (SELECT h.id FROM Horarios h WHERE h.fecha = ? "
            + "AND ((h.h_inicio < ? AND h.h_fin > ?) OR (h.h_inicio >= ? AND h.h_inicio < ?)))";
	
	
	private static Database db = new Database();
	private static final String SQL_GET_PARTIDOS_DISPUTADOS = 
			"select p.id"
			+ " from partidos p"
			+ " join horarios h on p.id_horario =  h.id"
			+ " where h.fecha < ? and p.id not in (select p.partido_id from jugador_estadisticas_partido p)";
	private static final String SQL_GET_PARTIDOS_FECHA_HORA = 
			"select h.*"
			+ " from partidos p"
			+ " join horarios h on p.id_horario =  h.id"
			+ " where p.id = ? ";
	private static final String SQL_UPDATE_RESULTADO_PARTIDO = 
			"update partidos "
			+ " set resultado = ?"
			+ " where id = ? ";

	/**
	 * Registra en la base de datos el partido creado.
	 * En el proceso debe eliminar los entrenamientos y franjas asociados a los jugadores.
	 * 
	 * @param id_equipo
	 * @param id_instalacion
	 * @param fecha_entrenamiento
	 * @param horaInicio
	 * @param horaFinal
	 */
	public boolean registrarPartido(int id_equipo, String nombreEquipoVisitante, String fechaEntrenamiento,
			String horaInicio, String horaFinal, boolean importante) {
		
		try (Connection con = db.getConnection()) {
			con.setAutoCommit(false);

			try (PreparedStatement pstDelete = con.prepareStatement(deleteFranjas)) {
				pstDelete.setInt(1, id_equipo);
				pstDelete.setString(2, fechaEntrenamiento);
				pstDelete.setString(3, horaInicio); 
				pstDelete.setString(4, horaFinal); 
				pstDelete.setString(5, horaInicio); 
				pstDelete.setString(6, horaFinal);

				pstDelete.executeUpdate();
			}
			
			try (PreparedStatement pstDelete = con.prepareStatement(deleteEntrenamientos)) {
				pstDelete.setInt(1, id_equipo);
				pstDelete.setString(2, fechaEntrenamiento);
				pstDelete.setString(3, horaInicio); 
				pstDelete.setString(4, horaFinal); 
				pstDelete.setString(5, horaInicio); 
				pstDelete.setString(6, horaFinal);

				pstDelete.executeUpdate();
			}

			int horarioId;
			try (PreparedStatement pstHorarios = con.prepareStatement(asignaHorario, Statement.RETURN_GENERATED_KEYS)) {
				pstHorarios.setString(1, horaInicio);
				pstHorarios.setString(2, horaFinal);
				pstHorarios.setString(3, fechaEntrenamiento);

				int filasAfectadasHorario = pstHorarios.executeUpdate();
				if (filasAfectadasHorario > 0) {
					try (ResultSet rs = pstHorarios.getGeneratedKeys()) {
						if (rs.next()) {
							horarioId = rs.getInt(1);
						} else {
							throw new SQLException("No se pudo obtener el horario_id generado.");
						}
					}
				} else {
					throw new SQLException("No se pudo insertar el horario.");
				}
			}

			try (PreparedStatement pst = con.prepareStatement(asignaPartido)) {
				pst.setString(1, nombreEquipoVisitante);
				pst.setInt(2, id_equipo);
				pst.setInt(3, horarioId);
				pst.setBoolean(4, importante);

				int filasAfectadasReserva = pst.executeUpdate();
				if (filasAfectadasReserva > 0) {
					con.commit();
					return true;
				} else {
					throw new SQLException("No se pudo insertar la asignación de instalación al equipo.");
				}
			}
		} catch (SQLException e) {
			System.out.println("ERROR al insertar los datos");
			e.printStackTrace();
			return false;
		}
	}

	public List<Integer> getPartidosDisputados() {
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		List<Integer> ids = new ArrayList<Integer>();
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_GET_PARTIDOS_DISPUTADOS);	
			DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("yyyy-MM-dd");
			String fecha = LocalDate.now().format(dateFormat);
			pst.setString(1, fecha);
			rs = pst.executeQuery();
			while(rs.next()) {
				ids.add(rs.getInt(1));
			}
			return ids;
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
		return ids;
	}
	
	public List<String> getPartidosFechaHora(int id) {
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		List<String> data = new ArrayList<String>();
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_GET_PARTIDOS_FECHA_HORA);	
			pst.setInt(1, id);
			rs = pst.executeQuery();
			if (rs.next()) {
				data.add(rs.getString("h_inicio"));
				data.add(rs.getString("h_fin"));
				data.add(rs.getString("fecha"));
			}
			return data;
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
		return data;
	}

	public void grabarResultado(int id, String resultado) {
		Connection con = null;
		PreparedStatement pst = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_UPDATE_RESULTADO_PARTIDO);	
			pst.setString(1, resultado);
			pst.setInt(2, id);
			pst.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
	}
	
	public boolean registrarMultiplesPartidos(List<Map<String, Object>> datos) {
		try (Connection con = db.getConnection()) {
			for (Map<String, Object> p : datos) {
				String nombre_equipo_visitante = p.get("nombre_equipo_visitante").toString();
				int id_equipo_local = Integer.parseInt(p.get("id_equipo_local").toString());
				boolean es_importante = (p.get("es_importante").toString().equals("0")) ? false : true;
				String h_inicio = p.get("hora_inicio").toString();
				String h_fin = p.get("hora_fin").toString();
				String fecha = p.get("fecha").toString();

				if (!registrarPartido(con, id_equipo_local, nombre_equipo_visitante, fecha, h_inicio, h_fin,
						es_importante)) {
					return false;
				}
			}
			return true;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	private void deleteFranjas(int id_equipo, String fechaEntrenamiento, String horaInicio, String horaFinal)
			throws SQLException {
		try (Connection con = db.getConnection();
				PreparedStatement pstDeleteFranjas = con.prepareStatement(deleteFranjas)) {
			pstDeleteFranjas.setInt(1, id_equipo);
			pstDeleteFranjas.setString(2, fechaEntrenamiento);
			pstDeleteFranjas.setString(3, horaFinal);
			pstDeleteFranjas.setString(4, horaInicio);
			pstDeleteFranjas.setString(5, horaInicio);
			pstDeleteFranjas.setString(6, horaFinal);

			pstDeleteFranjas.executeUpdate();
		}
	}

	private void deleteEntrenamientos(int id_equipo, String fechaEntrenamiento, String horaInicio, String horaFinal)
			throws SQLException {
		try (Connection con = db.getConnection();
				PreparedStatement pstDeleteEntrenamientos = con.prepareStatement(deleteEntrenamientos)) {
			pstDeleteEntrenamientos.setInt(1, id_equipo);
			pstDeleteEntrenamientos.setString(2, fechaEntrenamiento);
			pstDeleteEntrenamientos.setString(3, horaFinal);
			pstDeleteEntrenamientos.setString(4, horaInicio);
			pstDeleteEntrenamientos.setString(5, horaInicio);
			pstDeleteEntrenamientos.setString(6, horaFinal);

			pstDeleteEntrenamientos.executeUpdate();
		}
	}

	private int asignaHorarios(String fechaEntrenamiento, String horaInicio, String horaFinal) throws SQLException {
		int horarioId = -1;
		try (Connection con = db.getConnection();
				PreparedStatement pstHorarios = con.prepareStatement(asignaHorario, Statement.RETURN_GENERATED_KEYS)) {
			pstHorarios.setString(1, horaInicio);
			pstHorarios.setString(2, horaFinal);
			pstHorarios.setString(3, fechaEntrenamiento);

			int filasAfectadasHorario = pstHorarios.executeUpdate();
			if (filasAfectadasHorario > 0) {
				try (ResultSet rs = pstHorarios.getGeneratedKeys()) {
					if (rs.next()) {
						horarioId = rs.getInt(1);
					} else {
						throw new SQLException("No se pudo obtener el horario_id generado.");
					}
				}
			} else {
				throw new SQLException("No se pudo insertar el horario.");
			}
		}
		return horarioId;
	}

	private boolean registrarPartido(Connection con, int id_equipo, String nombreEquipoVisitante,
			String fechaEntrenamiento, String horaInicio, String horaFinal, boolean importante) throws SQLException {
		con.setAutoCommit(false);

		try {
			deleteFranjas(id_equipo, fechaEntrenamiento, horaInicio, horaFinal);

			deleteEntrenamientos(id_equipo, fechaEntrenamiento, horaInicio, horaFinal);

			int horarioId;
			horarioId = asignaHorarios(fechaEntrenamiento, horaInicio, horaFinal);

			try (PreparedStatement pst = con.prepareStatement(asignaPartido)) {
				pst.setString(1, nombreEquipoVisitante);
				pst.setInt(2, id_equipo);
				pst.setInt(3, horarioId);
				pst.setBoolean(4, importante);

				int filasAfectadasReserva = pst.executeUpdate();
				if (filasAfectadasReserva > 0) {
					con.commit();
					return true;
				} else {
					throw new SQLException("No se pudo insertar la asignación de partido.");
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
			try {
				con.rollback();
			} catch (SQLException ex) {
				ex.printStackTrace();
			}
			return false;
		} finally {
			try {
				con.setAutoCommit(true);
			} catch (SQLException ex) {
				System.out.println("ERROR al restaurar el autocommit: " + ex.getMessage());
				ex.printStackTrace();
			}
		}
	}

	public void showPartidos() {
		try {
			Connection con = db.getConnection();
			Statement st = con.createStatement();
			Util.printResultSet(st.executeQuery("select * from Partidos"));
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
