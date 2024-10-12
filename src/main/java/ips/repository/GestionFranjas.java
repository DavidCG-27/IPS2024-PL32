package ips.repository;

import ips.util.Database;

public class GestionFranjas {

	private static Database db = new Database();
	private String selectedEntrenadorDni;
	private String selectedEntrenadorNombre;
	private String selectedEntrenadorApellido;
	private String selectedJugadorDni;
	
	public void setEntrenadorDni(String dni) {
		selectedEntrenadorDni = dni;
	}
	
	public String getEntrenadorDni() {
		return selectedEntrenadorDni;
	}

	public String getSelectedEntrenador() {
		return selectedEntrenadorApellido + " " + selectedEntrenadorApellido + " - " + selectedEntrenadorDni;
		
	}

	public String getSelectedEntrenadorNombre() {
		return selectedEntrenadorNombre;
	}

	public void setSelectedEntrenadorNombre(String selectedEntrenadorNombre) {
		this.selectedEntrenadorNombre = selectedEntrenadorNombre;
	}

	public String getSelectedEntrenadorApellido() {
		return selectedEntrenadorDni;
	}

	public void setSelectedEntrenadorApellido(String selectedEntrenadorApellido) {
		this.selectedEntrenadorApellido = selectedEntrenadorApellido;
	}
	
	
	
}
