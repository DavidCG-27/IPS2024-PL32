package ips.service;

import ips.model.Credenciales;
import ips.repository.GestionCredenciales;

public class CredencialesService {

	private GestionCredenciales gestCred = new GestionCredenciales();
	private Credenciales usuarioActual = null;

	public boolean registro(String usuario, String contrasena, String rol) {
		return gestCred.aniadirCredenciales(usuario, contrasena, rol);
	}

	public Credenciales inicioSesion(String usuario, String contrasena) {
		Credenciales c = gestCred.findCredenciales(usuario, contrasena);
		if (c != null) {
			this.usuarioActual = c;
		}
		return c;
	}

	public boolean verificar(String usuario) {
		return gestCred.existeUsuario(usuario);
	}

	public Credenciales getUsuarioActual() {
		return usuarioActual;
	}

}
