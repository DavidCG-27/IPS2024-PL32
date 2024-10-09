package ips.repository;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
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

}
