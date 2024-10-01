

package ips.repository;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Date;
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

}
