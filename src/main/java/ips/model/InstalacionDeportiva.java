
package ips.model;

public class InstalacionDeportiva {
	
	private String id_instalacion;
	private String nombre_instalacion;
	
	public InstalacionDeportiva(String id, String nombre) {
		this.id_instalacion = id;
		this.nombre_instalacion = nombre;
	}

	public String getId_instalacion() {
		return id_instalacion;
	}

	public String getNombre_instalacion() {
		return nombre_instalacion;
	}
}
