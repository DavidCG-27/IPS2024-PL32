package ips.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import ips.repository.GestionEntradas;

public class EntradasService {
	private GestionEntradas gestEntr = new GestionEntradas();
	private Map<String, Integer> partidos;
	
	private String selectedDni;
	
	public String[] getSecciones() {

		return gestEntr.getSecciones();

	}

	public String[] getTribunas() {

		return gestEntr.getTribunas();

	}
	
	public int getMaxFila() {

		return gestEntr.getMaxFilas();

	}

	public int getMaxAsientos() {

		return gestEntr.getMaxAsientosFila();

	}

	public boolean compraEntradas(String tribuna, String seccion, int asientos,int id_partido) {
		if(id_partido == -1) {
			return false;
		}
		return gestEntr.compra(tribuna, seccion, asientos,id_partido);

	}

	public void mostrarEntradas() {

		gestEntr.mostrarTabla();
	}
	public String[][] getMatrizEntradas(String tribuna, String seccion,int id_partido) {
		return gestEntr.generarMatrizAsientosSeccion(tribuna, seccion,id_partido);
	}

	public float getPrecio(Date date, String tribuna) {
		return gestEntr.getPrecioAbono(date,tribuna);
		
	}

	public void comprarAbono(String nombre, String apellidos, String telefono, String direccion, Date fechaNacimiento, String tribuna, String seccion, double precio) {
		gestEntr.comprarNuevoAbono(selectedDni,nombre,apellidos,telefono,direccion,fechaNacimiento,tribuna,seccion,precio);
	}

	public List<String> cargarPartidos() {
		partidos = gestEntr.getPartidos();
		return new ArrayList<>(partidos.keySet());
	}

	public int getPartidoId(String selectedItem) {
		return partidos.getOrDefault(selectedItem, -1);
	}

	public void setSelectedDni(String dni) {
		selectedDni = dni;
	}

}
