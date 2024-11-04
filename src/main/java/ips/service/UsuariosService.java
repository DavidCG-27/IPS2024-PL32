package ips.service;

import ips.model.Accionista;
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
	
	public Accionista logIn(int id) {
		return gestUser.logged(id);
	}

	public boolean existeUsuario(String dni) {
		return gestUser.existeUsuario(dni);
	}
	
	
}
