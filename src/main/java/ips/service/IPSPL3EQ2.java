package ips.service;

import java.util.Date;

import ips.model.Empleado;
import ips.repository.GestionEmpleados;

/**
 * Clase servicio de la aplicación.
 * 
 * @author David
 *
 */
public class IPSPL3EQ2 {

	/**
	 * Crea un empleado y lo añade a la base de datos directamente.
	 * @param dni
	 * @param nombre
	 * @param apellido
	 * @param telefono
	 * @param fecha_nacimiento
	 * @param posicion
	 * @param salario
	 * @param esDeportivo
	 * @return
	 */
	public boolean crearYAniadirEmpleado(String dni, String nombre, String apellido, String telefono, Date fecha_nacimiento,
			String posicion, int salario, boolean esDeportivo) {
		return GestionEmpleados.aniadirEmpleados(crearEmpleado(dni, nombre, apellido, telefono, fecha_nacimiento,
				posicion, salario, esDeportivo));
	}
	
	/**
	 * Dados unos parametros, crea un empleado y lo devuelve
	 * @param dni
	 * @param nombre
	 * @param apellido
	 * @param telefono
	 * @param fecha_nacimiento
	 * @param posicion
	 * @param salario
	 * @param esDeportivo
	 * @return Empleado creado
	 */
	public Empleado crearEmpleado(String dni, String nombre, String apellido, String telefono, Date fecha_nacimiento,
			String posicion, int salario, boolean esDeportivo) {
		return new Empleado(dni, nombre, apellido, telefono, fecha_nacimiento, posicion, salario, esDeportivo);
	}
	
	/**
	 * Añade un empleado a la base de datos
	 * @param emp Empleado a añadir
	 * @return true si lo añadio y false en caso contrario
	 */
	public boolean aniadirEmpleado(Empleado emp) {
		return GestionEmpleados.aniadirEmpleados(emp);
	}

}
