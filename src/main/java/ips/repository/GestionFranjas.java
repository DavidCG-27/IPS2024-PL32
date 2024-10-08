package ips.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import ips.util.Database;

public class GestionFranjas {

	private static Database db = new Database();
	private String selectedDni;
	private List<String> equipos;
	
	private static String SELECCIONA_ENTRENADORES = "SELECT * FROM Empleados WHERE posicion = 'Entrenador'";
	private static String SELECCIONA_EQUIPOS_ENTRENADOR = "SELECT id_equipo,nombre,categoria FROM EQUIPOS WHERE id_primer_entrenador = ? or id_segundo_entrenador = ?";
	
	public List<String[]> getEntrenadores() {
		try (Connection con = db.getConnection(); Statement st = con.createStatement()) {
			List<String[]> result = new ArrayList<>();
			ResultSet rs = st.executeQuery(SELECCIONA_ENTRENADORES);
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
	
	public List<String> getEquiposEntrenador(String entrenadorDni){
		try (Connection con = db.getConnection(); PreparedStatement pst = con.prepareStatement(SELECCIONA_EQUIPOS_ENTRENADOR)) {
			List<String[]> equipos = new ArrayList<>();

			pst.setString(1, entrenadorDni);
			pst.setString(2, entrenadorDni);
			ResultSet rs = pst.executeQuery();
			
			while (rs.next()) {
				String dni = rs.getString(1);
				String nombre = rs.getString(2);
				String apellido = rs.getString(3);
				rs.getString(5);
				int salario = rs.getInt(7);
				// ---------------------------------------
				
			}
			rs.close();
			return result;
		} catch (SQLException e) {
			System.out.println("ERROR al acceder a la base de datos");
			e.printStackTrace();
			return new ArrayList<>();
		}
	}
}
