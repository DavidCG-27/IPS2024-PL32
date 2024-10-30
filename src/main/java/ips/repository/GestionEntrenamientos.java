package ips.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import ips.util.Database;

public class GestionEntrenamientos {

	private static Database db = new Database();
	
	/**
	 * Dado una fecha, hora de inicio y hora de fin.
	 * Busca las instalaciones que no tengan compromiso en esa instancia de tiempo
	 * con la finalidad de mostrar al gerente únicamente las instalaciones
	 * disponibles para asignar un entrenamiento.
	 * 
	 * @param selectedDate La fecha en formato "YYYY-MM-DD".
	 * @param horaIni La hora de inicio en formato 24h.
	 * @param minIni Los minutos de inicio.
	 * @param horaFin La hora de fin en formato 24h.
	 * @param minFin Los minutos de fin.
	 * @return Una lista de instalaciones disponibles.
	 */
	public List<String[]> getInstalacionesParaHorario(Date selectedDate, int horaIni, int minIni, int horaFin, int minFin) {
	    List<String[]> result = new ArrayList<>();

	    String horaInicio = String.format("%02d:%02d", horaIni, minIni);
	    String horaFinal = String.format("%02d:%02d", horaFin, minFin);

	    String query = "SELECT id, nombre_instalacion FROM Instalaciones WHERE id NOT IN " 
	    		+ "(SELECT ai.instalacion_id FROM Horarios h "
	    		+ "JOIN Asignacion_Instalacion ai ON h.id = ai.horario_id "
				+ "WHERE h.fecha = ? AND (h.h_inicio > ? AND h.h_fin < ?) "
				+ "UNION ALL "
				+ "SELECT ar.instalacion_id FROM Horarios h " 
				+ "JOIN Asignacion_reserva_instalacion ar ON h.id = ar.horario_id "
				+ "WHERE h.fecha = ? AND (h.h_inicio > ? AND h.h_fin < ?))";


	    try (Connection conn = db.getConnection(); PreparedStatement stmt = conn.prepareStatement(query)) {

	        java.sql.Date sqlDate = new java.sql.Date(selectedDate.getTime());
	        stmt.setDate(1, sqlDate);
	        System.out.println("Set Date 1: " + sqlDate);
	        
	        stmt.setString(2, horaFinal);
	        System.out.println("Set String 2: " + horaFinal);
	        
	        stmt.setString(3, horaInicio);
	        System.out.println("Set String 3: " + horaInicio);
	        
	        stmt.setDate(4, sqlDate);
	        System.out.println("Set Date 4: " + sqlDate);
	        
	        stmt.setString(5, horaFinal);
	        System.out.println("Set String 5: " + horaFinal);
	        
	        stmt.setString(6, horaInicio);
	        System.out.println("Set String 6: " + horaInicio);

	        ResultSet rs = stmt.executeQuery();
	        while (rs.next()) {
	            String[] item = new String[2];
	            item[0] = String.valueOf(rs.getInt("id"));
	            item[1] = rs.getString("nombre_instalacion");
	            result.add(item);
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    
	    return result; 
	}

	/**
	 * Registra en la base de datos el nuevo entrenamiento creado.
	 * @param id_equipo
	 * @param id_instalacion
	 * @param fecha_entrenamiento
	 * @param horaInicio
	 * @param horaFinal
	 */
	public boolean registrarEntrenamiento(int id_equipo, int id_instalacion, java.sql.Date fecha_entrenamiento, String horaInicio,
			String horaFinal) {
		String asignaInstalacion = "INSERT INTO Asignacion_Instalacion (instalacion_id, horario_id, equipo_id) VALUES (?, ?, ?)";
		String asignaHorario = "INSERT INTO Horarios (h_inicio, h_fin, fecha)  VALUES (?, ?, ?)";
		
		try (Connection con = db.getConnection()) {
			con.setAutoCommit(false);
			
			int horarioId;
			try (PreparedStatement pstHorarios = con.prepareStatement(asignaHorario, Statement.RETURN_GENERATED_KEYS)) {
				pstHorarios.setString(1, horaInicio);
				pstHorarios.setString(2, horaFinal);
				LocalDate fecha = LocalDate.now();
				pstHorarios.setDate(3, java.sql.Date.valueOf(fecha));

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
			try (PreparedStatement pst = con.prepareStatement(asignaInstalacion)) {
				pst.setInt(1, id_instalacion);
				pst.setInt(2, horarioId);
				pst.setInt(3, id_equipo);

				int filasAfectadasReserva = pst.executeUpdate();
				if (filasAfectadasReserva > 0) {
					con.commit();
					return true;
				} else {
					throw new SQLException("No se pudo insertar la asignacion de instalacion al equipo");
				}
			}
		} catch (SQLException e) {
			System.out.println("ERROR al insertar los datos");
			e.printStackTrace();
			return false;
		}
	}

	
	public boolean insertReservaYHorario(int instalacionId, String nombreUsuario, int tarjeta, String hInicio,
			String hFin, String fecha) {
		String insertReservaSql = "INSERT INTO Asignacion_reserva_instalacion (instalacion_id, horario_id, nombre_usuario, tarjeta) VALUES (?, ?, ?, ?)";
		String insertHorarioSql = "INSERT INTO Horarios (h_inicio, h_fin, fecha)  VALUES (?, ?, ?)";

		try (Connection con = db.getConnection()) {
			con.setAutoCommit(false);

			int horarioId;
			try (PreparedStatement pstmt = con.prepareStatement(insertHorarioSql, Statement.RETURN_GENERATED_KEYS)) {
				pstmt.setString(1, hInicio);
				pstmt.setString(2, hFin);
				pstmt.setString(3, fecha);

				int filasAfectadasHorario = pstmt.executeUpdate();
				if (filasAfectadasHorario > 0) {
					try (ResultSet rs = pstmt.getGeneratedKeys()) {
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

			try (PreparedStatement pst = con.prepareStatement(insertReservaSql)) {
				pst.setInt(1, instalacionId);
				pst.setInt(2, horarioId);
				pst.setString(3, nombreUsuario);
				pst.setInt(4, tarjeta);

				int filasAfectadasReserva = pst.executeUpdate();
				if (filasAfectadasReserva > 0) {
					con.commit();
					return true;
				} else {
					throw new SQLException("No se pudo insertar la reserva.");
				}
			}
		} catch (SQLException e) {
			System.out.println("ERROR al insertar los datos");
			e.printStackTrace();
			return false;
		}
	}


}
