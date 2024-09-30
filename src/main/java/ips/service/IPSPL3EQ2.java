package ips.service;

import java.util.Date;
import java.util.List;

import ips.model.Empleado;
import ips.repository.GestionEmpleados;
import ips.repository.GestionEntradas;
import ips.repository.GestionEquipos;
import ips.util.Database;


/**
 * Clase servicio de la aplicación.
 * 
 * @author David
 *
 */
public class IPSPL3EQ2 {

	private GestionEquipos gestEquipos;
	private GestionEmpleados gestEmpl;
	private Database db;
	private GestionEntradas gestEntr;
	public IPSPL3EQ2() {
		this.gestEquipos = new GestionEquipos();
		this.gestEmpl = new GestionEmpleados();
		this.db = new Database();
		this.db.createDatabase(true);
		this.gestEntr = new GestionEntradas();
	}

	/**
	 * Crea un empleado y lo añade a la base de datos directamente.
	 * 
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
	public boolean crearYAniadirEmpleado(String dni, String nombre, String apellido, String telefono,
			Date fecha_nacimiento, String posicion, int salario, boolean esDeportivo) {

		return this.gestEmpl.aniadirEmpleados(
				crearEmpleado(dni, nombre, apellido, telefono, fecha_nacimiento, posicion, salario, esDeportivo));
	}

	/**
	 * Dados unos parametros, crea un empleado y lo devuelve
	 * 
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
			String posicion, int salario, boolean esDeportivo6) {
		return new Empleado(dni, nombre, apellido, telefono, fecha_nacimiento, posicion, salario, esDeportivo);
	}

	/**
	 * Añade un empleado a la base de datos
	 *  
	 * @param emp Empleado a añadir
	 * @return true si lo añadio y false en caso contrario
	 */
	public boolean aniadirEmpleado(Empleado emp) {
		return this.gestEmpl.aniadirEmpleados(emp);
	}

	public String[] getPuestosTrabajo(boolean esDeportivo) {
		return this.gestEmpl.puestosDisponibles(esDeportivo);
	}

	/**
	 * Devuelve una lista con el toString de todos los empleados disponibles
	 * 
	 * @return
	 */
<<<<<<< Upstream, based on origin/rama_david
	public List<String[]> getEmpleados() {
		return gestEmpl.getEmpleadosListaString();
	}

	public String[] getSecciones() {
		return gestEntr.getSecciones();
	}

	public String[] getTribunas() {
		return gestEntr.getTribunas();
=======
	public List<String> getEmpleados() {
<<<<<<< Upstream, based on origin/rama_david
		// TODO Auto-generated method stub
		return null;
>>>>>>> fca27ba Avances en historia de usuario número 25532
=======
		return gestEmpl.getEmpleadosListaString();
>>>>>>> 66bbb34 Nuevos avances en historia de usuario Creado metodo toString en clase Empleado
	}
	
	public List<String> getEntrenadores(){
		return gestEquipos.getEntrenadores();
	}

}
