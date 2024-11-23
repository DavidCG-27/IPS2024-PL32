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
			+ " where h.fecha < ? and p.id not in (select partido_id from jugador_estadisticas_partido)";
	private static final String SQL_GET_PARTIDOS_FECHA_HORA = 
			"select h.*"
			+ " from partidos p"
			+ " join horarios h on p.id_horario =  h.id"
			+ " where p.id = ? ";
	private static final String SQL_UPDATE_RESULTADO_PARTIDO = 
			"update partidos "
			+ " set resultado = ?"
			+ " where id = ? ";
	private static final String SQL_INSERT_ESTADISTICAS_PARTIDO =
			"insert into jugador_estadisticas_partido"
			+ " (jugador_id, partido_id, minutos) values (?, ?, ?)";
	
	private static final String SQL_GET_ESTADISTICAS =
			"select id from jugador_estadisticas_partido"
			+ " where jugador_id = ? and partido_id = ?";
	
	private static final String SQL_GET_MINUTOS_TOTALES =
			"select minutos from jugador_estadisticas_partido"
			+ " where jugador_id = ? and partido_id = ?";
	
	private static final String SQL_GET_MINUTOS_EVENTO =
			"select minuto from jugador_evento"
			+ " where id = ?"
			+ " order by minuto ASC";
	
	private static final String SQL_JUGADOR_LESION =
			"select * from jugador_evento where evento = 'Lesion' and id in (select id from jugador_estadisticas_partido "
			+ " where jugador_id = ? and partido_id = ?)";
	
	private static final String SQL_DOBLE_AMARILLA =
			"select * from jugador_evento where evento = 'Amarilla' and id in (select id from jugador_estadisticas_partido "
			+ " where jugador_id = ? and partido_id = ?)";
	
	private static final String SQL_EXPULSADO =
			"select * from jugador_evento where evento = 'Roja' and id in (select id from jugador_estadisticas_partido "
			+ " where jugador_id = ? and partido_id = ?)";
	
	private static final String SQL_INSERT_EVENTO =
			"insert into jugador_evento (id, evento, minuto) values (?, ?, ?)";
	
	private static final String SQL_GET_MINUTOS =
			"select minutos"
			+ " from jugador_estadisticas_partido"
			+ " where jugador_id = ? and partido_id = ?";
			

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

	public void showPartidos() {
		try {
			Connection con = db.getConnection();
			Statement st = con.createStatement();
			Util.printResultSet(st.executeQuery("select * from Partidos"));
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public void insertarEstadisticas(int jugador_id, int partido_id, int minutos) {
		Connection con = null;
		PreparedStatement pst = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_INSERT_ESTADISTICAS_PARTIDO);			
			pst.setInt(1, jugador_id);
			pst.setInt(2, partido_id);
			pst.setInt(3, minutos);
			pst.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
	}

	public int getEstadisticas(int jugador_id, int partido_id) {
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_GET_ESTADISTICAS);			
			pst.setInt(1, jugador_id);
			pst.setInt(2, partido_id);
			rs = pst.executeQuery();
			if (rs.next()) {
				return rs.getInt(1);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
		return -1;
	}

	public int getEventoMinuto(int estadisticasId) {
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_GET_MINUTOS_EVENTO);			
			pst.setInt(1, estadisticasId);
			rs = pst.executeQuery();
			if (rs.next()) {
				return rs.getInt(1);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
		return 0;
	}

	public int getMinutosTotales(int jugador_id, int partido_id) {
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_GET_MINUTOS_TOTALES);			
			pst.setInt(1, jugador_id);
			pst.setInt(2, partido_id);
			rs = pst.executeQuery();
			if (rs.next()) {
				return rs.getInt(1);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
		return -1;
	}

	public void insertarEvento(int estadisticasId, String evento, int minuto) {
		Connection con = null;
		PreparedStatement pst = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_INSERT_EVENTO);			
			pst.setInt(1, estadisticasId);
			pst.setString(2, evento);
			pst.setInt(3, minuto);
			pst.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
	}

	public boolean estaLesionado(int jugador_id, int partido_id) {
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_JUGADOR_LESION);			
			pst.setInt(1, jugador_id);
			pst.setInt(2, partido_id);
			rs = pst.executeQuery();
			if (rs.next()) {
				return true;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
		return false;
	}

	public boolean getDobleAmarilla(int jugador_id, int partido_id) {
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_DOBLE_AMARILLA);			
			pst.setInt(1, jugador_id);
			pst.setInt(2, partido_id);
			rs = pst.executeQuery();
			if (rs.next()) {
				return true;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
		return false;
	}

	public boolean getExpulsado(int jugador_id, int partido_id) {
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_EXPULSADO);			
			pst.setInt(1, jugador_id);
			pst.setInt(2, partido_id);
			rs = pst.executeQuery();
			if (rs.next()) {
				return true;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
		return false;
	}

	public int getMinutos(int jugador_id, int partido_id) {
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_GET_MINUTOS);			
			pst.setInt(1, jugador_id);
			pst.setInt(2, partido_id);
			rs = pst.executeQuery();
			if (rs.next()) {
				return rs.getInt(1);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
		return -1;
	}

	public boolean getEstadisticasJugador(int jugador_id, int partido_id) {
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_GET_MINUTOS);			
			pst.setInt(1, jugador_id);
			pst.setInt(2, partido_id);
			rs = pst.executeQuery();
			if (rs.next()) {
				return true;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
		return false;
	}
}
