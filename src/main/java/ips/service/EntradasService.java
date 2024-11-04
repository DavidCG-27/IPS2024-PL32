package ips.service;

import java.util.Date;

import ips.repository.GestionEntradas;

public class EntradasService {
	private GestionEntradas gestEntr = new GestionEntradas();
	

	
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

	public boolean compraEntradas(String tribuna, String seccion, int asientos) {

		return gestEntr.compra(tribuna, seccion, asientos);

	}

	public void mostrarEntradas() {

		gestEntr.mostrarTabla();
	}
	public boolean[][] getMatrizEntradas(String tribuna, String seccion) {
		return gestEntr.generarMatrizAsientosSeccion(tribuna, seccion);
	}

	public float getPrecio(Date date, String tribuna) {
		return gestEntr.getPrecioAbono(date,tribuna);
		
	}

	public void comprarAbono(String nombre, String apellidos, String telefono, String direccion, Date fechaNacimiento, String tribuna, String seccion, double precio) {
		gestEntr.compraAbono(nombre,apellidos,telefono,direccion,fechaNacimiento,tribuna,seccion,precio);
	}

}
