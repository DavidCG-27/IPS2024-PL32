
package ips.repository;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import ips.model.Empleado;
import ips.util.Database;

public class GestionEquipos {

	private static Database db = new Database();
	
	/**
	 * Solicita la lista de empleados que sean entrenadores, como forma de ofrecerlos como opcion a ser
	 * el primer o segundo entrenador del equipo.
	 * @return
	 */
	public List<String> getEntrenadores() {
		try(Connection con = db.getConnection();
			Statement st = con.createStatement();)
		{
			ResultSet rs = st.executeQuery("SELECT * FROM Empleados where posicion = 'Entrenador'");
			List<String> result = new ArrayList<>();
			
	        while (rs.next()) {
		        String dni = rs.getString(1);
		    	String nombre = rs.getString(2);
		    	String apellido = rs.getString(3);
		    	//String telefono = rs.getString(4);
		    	Date fecha_nacimiento = (Date) rs.getObject(5);
		    	result.add(nombre+" "+apellido+" ("+fecha_nacimiento+") -"+dni);
	        }
	        return result;
		}
		catch(SQLException e) {
			System.out.println("ERROR al acceder a la base de datos");
			e.printStackTrace();
		}
		return null;
	}

}
