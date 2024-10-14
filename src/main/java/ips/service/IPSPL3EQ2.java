

package ips.service;

import java.util.Date;
import java.util.List;
import java.util.UUID;

import ips.model.Empleado;
import ips.model.Merchandising;
import ips.repository.GestionEmpleados;
import ips.repository.GestionMerchandising;
import ips.repository.GestionEntradas;
import ips.repository.GestionEquipos;
import ips.repository.GestionFranjas;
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
	private GestionMerchandising gestMerch;
	private Database db;
	private GestionEntradas gestEntr;
	private GestionFranjas gestFranjas;
	
	public IPSPL3EQ2() { 
		this.gestEquipos = new GestionEquipos();
		this.gestEmpl = new GestionEmpleados();
		this.db = new Database();
		this.db.createDatabase(true);
		this.db.loadDatabase();
		this.gestEntr = new GestionEntradas();
		this.gestMerch = new GestionMerchandising();
		this.gestFranjas = new GestionFranjas();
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
			String fecha_nacimiento, String posicion, int salario, boolean esDeportivo) {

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
	public Empleado crearEmpleado(String dni, String nombre, String apellido, String telefono, String fecha_nacimiento,
			String posicion, int salario, boolean esDeportivo) {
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
	
	public List<Merchandising> getMerchandising(){
		return gestMerch.getMerchandising();
	}
	

	/**
	 * Devuelve una lista con el toString de todos los empleados disponibles
	 * 
	 * @return
	 */
	public List<String[]> getEmpleados() {
		return gestEmpl.getEmpleadosListaString();
	}

	public String[] getSecciones() {
		return gestEntr.getSecciones();
	}

	public String[] getTribunas() {
		return gestEntr.getTribunas();
	}
	
	/**
	 * Busca a los entrenadores disponibles.
	 * @return
	 */
	public List<String[]> getEntrenadores(){ 
		return gestEquipos.getEntrenadores();
	}
	
	/**
	 * Busca a los jugadores dependiendo de la categoria para ser elegidos.
	 * @param categoria
	 * @return
	 */
	public List<String[]> getJugadores(String categoria){ 
		switch (categoria) {
        case "Pre-Benjamin":
        	return gestEquipos.getJugadores(6,8);
        case "Benjamin":
        	return gestEquipos.getJugadores(9,10);
        case "Alevin":
        	return gestEquipos.getJugadores(11,12);
        case "Infantil":
        	return gestEquipos.getJugadores(13,14);
        case "Cadete":
        	return gestEquipos.getJugadores(15,16);
        case "Juvenil":
        	return gestEquipos.getJugadores(17,19);
        case "Equipo Filial":
        	return gestEquipos.getJugadores(17,23);
        default: //TANTO FILIAL COMO PRIMER EQUIPO
            return gestEquipos.getJugadores(17,100);
		}
	}
	
	/**
	 * Registra el equipo en la base de datos, incluyendo a los jugadores que participaran en el equipo.
	 * @param id
	 * @param profesional
	 * @param categoria
	 * @param nombre
	 * @param primero
	 * @param segundo
	 * @return
	 */
	public boolean registrarEquipo(String id, boolean profesional, String categoria, String nombre, String primero, String segundo,List<String> datosJugadores) {
		return gestEquipos.registrarEquipoYJugadores(id,nombre,profesional,categoria,primero,segundo,datosJugadores);
	}
	
	/**
	 * Retorna los datos basicos de un empleado en un array de String
	 * @param dni DNI del empleado
	 * @return En un array, el nombre, apellido, telefono, fecha de nacimiento y salario.
	 */
	public String[] obtenerDatosEmpleado(String dni) {
		return gestEmpl.obtenerDatosEmpleado(dni);
	}

	public void actualizarEmpleado(String[] datos, String dni_empleado) {
		gestEmpl.actualizarEmpleado(datos, dni_empleado);
		
	}
	
	/**
	 * Elimina al empleado con dni pasado como parametro
	 * @param dni_empleado dni del empleado a eliminar
	 */
	public boolean eliminarEmpleado(String dni_empleado) {
		return gestEmpl.eliminarEmpleado(dni_empleado);
	}
	 
	public String generarIDEquipo() {
		return UUID.randomUUID().toString();

	}
	
	/**
	 * Comprueba que el DNI no este asociado a ningun empleado más
	 * @param dni 
	 * @return true si no existe el DNI en la base de datos o false en caso contrario
	 */
	public boolean compruebaDni(String dni) {
		return gestEmpl.compruebaDni(dni);
	}

	


	
	public int getMaxFila() {
		return gestEntr.getMaxFilas();
	}
	public int getMaxAsientos() {
		return gestEntr.getMaxAsientosFila();
	}

	public boolean compraEntradas(String tribuna, String seccion,int asientos) {
		return gestEntr.compra(tribuna, seccion, asientos);
		
	}

	public void mostrarEntradas() {
		gestEntr.mostrarTabla();
		
	}

	public void setSelectedTrainer(String dni, String nombre, String apellido) {
		gestFranjas.setEntrenadorDni(dni);
		gestFranjas.setSelectedEntrenadorNombre(nombre);
		gestFranjas.setSelectedEntrenadorApellido(apellido);
		
	}

	public String getEntrenadorSeleccionado() {
		return gestFranjas.getSelectedEntrenador();
	}

	public List<String[]> getJugadoresDeEntrenador(String entrenadorDNI) {
		return gestFranjas.getJugadoresDeEntrenador(entrenadorDNI);
	}

	public String getEntrenadorSeleccionadoDni() {
		return gestFranjas.getEntrenadorDni();
	}

	public void setSelectedPlayer(String dni, String nombre, String apellido) {
		gestFranjas.setSelectedPlayer(dni,nombre,apellido);
		
	}

	public String getCurrentErrorFranjas() {
		return gestFranjas.getCurrentError();
	}

	public boolean checkDataFranjas(Date dia, Date horaInicio, Date horaFinal) {
		return gestFranjas.checkData(dia,horaInicio,horaFinal);
	}

	public void agregarFranjaEntrevistas(Date date, Date value, Date value2) {
		gestFranjas.nuevaFranja(date,value,value);
		
	}

	
}
