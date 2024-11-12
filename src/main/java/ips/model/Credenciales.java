package ips.model;

public class Credenciales {

	private String usuario;
	private String contrasena;
	private String rol;
	
	public String getUsername() {
		return usuario;
	}

	public String getPassword() {
		return contrasena;
	}

	public String getRol() {
		return rol;
	}

	public Credenciales(String usuario, String contrasena, String rol) {
		this.usuario = usuario;
		this.contrasena = contrasena;
		this.rol = rol;
	}
	
}
