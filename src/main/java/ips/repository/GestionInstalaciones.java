package ips.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import ips.model.InstalacionDeportiva;
import ips.util.Database;

public class GestionInstalaciones {

	private static Database db = new Database();

	/**
	 * Solicita todos los horarios registrados a cada instalacion con la finalidad
	 * de mostrarlos al gestor.
	 * 
	 * @return
	 */
	public List<String[]> getHorarios() {
	    try (Connection con = db.getConnection(); Statement st = con.createStatement()) {
	        List<String[]> result = new ArrayList<>();
	        ResultSet rs = st.executeQuery(
	                "SELECT i.id AS instalacion_id, i.nombre_instalacion, ai.horario_id, "
	                        + "h.h_inicio, h.h_fin, h.fecha, e.nombre FROM Instalaciones i "
	                        + "INNER JOIN Asignacion_Instalacion ai ON i.id = ai.instalacion_id "
	                        + "INNER JOIN Horarios h ON ai.horario_id = h.id "
	                        + "INNER JOIN Equipos e ON ai.equipo_id = e.id_equipo;");

	        while (rs.next()) {
	            String nombreInstalacion = rs.getString(2);
	            String hInicio = rs.getString(4);
	            String hFin = rs.getString(5);
	            String fecha = rs.getString(6);
	            String nombreEquipo = rs.getString(7); 

	            String[] item = new String[5]; 
	            LocalTime hFinalReserva = LocalTime.parse(hFin, DateTimeFormatter.ofPattern("HH:mm"));
	            
	            LocalTime hFinalReservaMasBloqueo = hFinalReserva.plusHours(1).plusMinutes(30);
	            
	            hFin = hFinalReservaMasBloqueo.format(DateTimeFormatter.ofPattern("HH:mm"));
	            item[0] = hInicio;
	            item[1] = hFin;
	            item[2] = fecha;
	            item[3] = nombreEquipo;
	            item[4] = nombreInstalacion; 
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
	 * Obtiene una lista de las instalaciones desde la base de datos.
	 * 
	 * @return List<String> con la representación en cadena de cada objeto Instalacion.
	 */
	public List<String> getInstalaciones() {
	    List<String> result = new ArrayList<>();
	    
	    try (Connection con = db.getConnection(); Statement st = con.createStatement()) {
	        ResultSet rs = st.executeQuery(
	                "SELECT i.id AS instalacion_id, i.nombre_instalacion FROM Instalaciones i;");

	        while (rs.next()) {
	            int instalacionId = rs.getInt(1); 
	            String nombreInstalacion = rs.getString(2);
	            
	            InstalacionDeportiva instalacion = new InstalacionDeportiva(instalacionId, nombreInstalacion);
	            result.add(instalacion.toString());
	        }
	        rs.close();
	    } catch (SQLException e) {
	        System.out.println("ERROR al acceder a la base de datos");
	        e.printStackTrace();
	    }
	    
	    return result;
	}
	
	public boolean insertReservaYHorario(int instalacionId, int horarioId, String nombreUsuario, int tarjeta, String hInicio, String hFin, String fecha) {
	    String insertReservaSql = "INSERT INTO Asignacion_reserva_instalacion (instalacion_id, horario_id, nombre_usuario, tarjeta) VALUES (?, ?, ?, ?)";
	    String insertHorarioSql = "INSERT INTO Horarios (h_inicio, h_fin, fecha) VALUES (?, ?, ?)";

	    try (Connection con = db.getConnection()) {
	        con.setAutoCommit(false);

	        try (PreparedStatement pst = con.prepareStatement(insertReservaSql);
	             PreparedStatement pstmt = con.prepareStatement(insertHorarioSql)) {

	            pst.setInt(1, instalacionId);
	            pst.setInt(2, horarioId);
	            pst.setString(3, nombreUsuario);
	            pst.setInt(4, tarjeta);
	            int filasAfectadasReserva = pst.executeUpdate();

	            pstmt.setString(1, hInicio);
	            pstmt.setString(2, hFin);
	            pstmt.setString(3, fecha);
	            int filasAfectadasHorario = pstmt.executeUpdate();

	            if (filasAfectadasReserva > 0 && filasAfectadasHorario > 0) {
	                con.commit();
	                return true;
	            } else {
	                con.rollback();
	                return false;
	            }
	        } catch (SQLException e) {
	            con.rollback();
	            System.out.println("ERROR al insertar los datos");
	            e.printStackTrace();
	            return false;
	        }
	    } catch (SQLException e) {
	        System.out.println("ERROR al acceder a la base de datos");
	        e.printStackTrace();
	        return false;
	    }
	}


	
}
