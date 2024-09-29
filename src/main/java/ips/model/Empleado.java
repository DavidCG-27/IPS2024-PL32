package ips.model;

public class Empleado {
	private String nombre;
	private String apellido;
	private String dni;
	private String fecha_nacimiento;
	private String posicion;
	private int salario;
	private boolean esDeportivo;
	
	public Empleado(String nombre, String apellido, String dni, String fecha_nacimiento, String posicion, int salario,
			boolean esDeportivo) {
		setNombre(nombre);
		setApellido(apellido);
		setDni(dni);
		setFechaNacimiento(fecha_nacimiento);
		setPosicion(posicion);
		setSalario(salario);
		setEsDeportivo(esDeportivo);
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getApellido() {
		return apellido;
	}
	public void setApellido(String apellido) {
		this.apellido = apellido;
	}
	public String getDni() {
		return dni;
	}
	public void setDni(String dni) {
		this.dni = dni;
	}
	public String getFechaNacimiento() {
		return fecha_nacimiento;
	}
	public void setFechaNacimiento(String fecha_nacimiento) {
		this.fecha_nacimiento = fecha_nacimiento;
	}
	public String getPosicion() {
		return posicion;
	}
	public void setPosicion(String posicion) {
		this.posicion = posicion;
	}
	public int getSalario() {
		return salario;
	}
	public void setSalario(int salario) {
		this.salario = salario;
	}
	public boolean isEsDeportivo() {
		return esDeportivo;
	}
	public void setEsDeportivo(boolean esDeportivo) {
		this.esDeportivo = esDeportivo;
	}
	
	
}
