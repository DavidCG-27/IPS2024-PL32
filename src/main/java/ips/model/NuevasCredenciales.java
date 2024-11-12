package ips.model;

public class NuevasCredenciales {
	
	private String username;
	private String password;
	private String rol;
	
	public String getUsername() {
		return username;
	}

	public String getPassword() {
		return password;
	}

	public String getRol() {
		return rol;
	}

	public NuevasCredenciales(String username, String password, String rol) {
		this.username = username;
		this.password = password;
		this.rol = rol;
	}
	
	

}
