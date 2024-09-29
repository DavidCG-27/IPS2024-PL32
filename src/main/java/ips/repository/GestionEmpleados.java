package ips.repository;

import ips.model.Empleado;

public class GestionEmpleados {
	
	/**
	 * Añade empleados a la base de datos
	 * @param empleado Empleado a añadir
	 */
	public static void aniadirEmpleados(Empleado empleado) {
		String query = "INSERT INTO Empleado (dni, nombre, apellido, telefono, fecha_nacimiento, posicion, salario, es_deportivo) "
				+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
		
	}
	
}
