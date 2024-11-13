package ips.service;

import ips.repository.GestionUsuarios;

public class UsuariosService {

private GestionUsuarios gestUser;

	private int idUsuario;
	
	public UsuariosService() {
		this.gestUser = new GestionUsuarios();
	}
	
	public void insertarUsuario(String...strings) {
		this.idUsuario = gestUser.insertarUsuario(strings);
	}

	public int getId() {
		return idUsuario;
	}
	

	public boolean existeUsuario(String dni) {
		return gestUser.existeUsuario(dni);
	}
	
	
}
