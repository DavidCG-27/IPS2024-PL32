package ips.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.*;

import ips.model.DemoJdbc;
import ips.model.Empleado;

public class GestionEmpleados {

	private static final List<String> puestosDeportivos = new ArrayList<String>(Arrays.asList("Jugador", "Entrenador"));
	private static final List<String> puestosNoDeportivos = new ArrayList<String>(Arrays.asList("Gerente", "Vendedor de entradas/abonos", "Encargados de tienda", "Gestor de instalaciones", "Empleados de tienda", "Jardinería", "Cocina", "Director de comunicaciones"));

	/**
	 * Añade empleados a la base de datos
	 * 
	 * @param empleado Empleado a añadir
	 * @return true si se añadio correctamente o false en caso contrario
	 */
	public static boolean aniadirEmpleados(Empleado empleado) {
		String query = "INSERT INTO Empleado (dni, nombre, apellido, telefono, fecha_nacimiento, posicion, salario, es_deportivo) "
				+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
		Connection con = null;
		PreparedStatement pst = null;
		try {
			con = DriverManager.getConnection(DemoJdbc.URL);
			pst = con.prepareStatement(query);

			pst.setString(1, empleado.getDni());
			pst.setString(2, empleado.getNombre());
			pst.setString(3, empleado.getApellido());
			pst.setString(4, empleado.getTelefono());
			pst.setDate(5, new java.sql.Date(empleado.getFechaNacimiento().getTime()));
			pst.setString(6, empleado.getPosicion());
			pst.setInt(7, empleado.getSalario());
			pst.setBoolean(8, empleado.isDeportivo());

			pst.execute();

			con.commit();

		} catch (SQLException e) {
			return false;
		} finally {
			// Cerramos las conexiones
			try {
				if (pst != null)
					pst.close();
				if (con != null)
					con.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return true;

	}
	
	/**
	 * Devuelve una lista con los puestos disponibles según si es deportivo o no
	 * @param esDeportivo true si es deportivo y false si no
	 * @return lista de puestos disponibles
	 */
	public List<String> puestosDisponibles(boolean esDeportivo) {
		if(esDeportivo) {
			return puestosDeportivos;
		}
		else {
			return puestosNoDeportivos;
		}
	}

}
