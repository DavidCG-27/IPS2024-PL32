package ips.model;

public class Credenciales {

	private String usuario;
	private String contrasena;
	private String rol;
	
	public String getUsuario() {
		return usuario;
	}

	public String getContrasena() {
		return contrasena;
	}

	public String getRol() {
		return rol;
	}

	public Credenciales(String usuario, String contrasena, String rol) {
		super();
		this.usuario = usuario;
		this.contrasena = contrasena;
		this.rol = rol;
	}
	
}
