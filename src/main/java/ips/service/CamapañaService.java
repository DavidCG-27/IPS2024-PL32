package ips.service;

import java.util.List;

import ips.repository.GestionAcciones;
import ips.repository.GestionCampañas;

public class CamapañaService {
	private int fase = 0;
	private int accionesTotales;
	private int accionesDisponibles;
	private GestionCampañas gestCamapañas;
	private GestionAcciones gestAcciones;
	
	public CamapañaService() {
		this.gestCamapañas = new GestionCampañas();
		this.gestAcciones = new GestionAcciones();
	}

	public void lanzarCampaña(int acciones) {
		this.accionesTotales = acciones;
		this.accionesDisponibles = acciones;
		this.fase = 1;
		int id = gestCamapañas.insertCampaña(fase, acciones);
		List<Integer> ids = gestAcciones.findAcciones(id, acciones);
		gestAcciones.linkCampaña(ids, id);
		ids.clear();
	}

	public int getFase() {
		return fase;
	}

	public int getAccionesCamapaña() {
		return accionesTotales;
	}

	public void terminarCampaña() {
		fase = 0;
		accionesTotales = 0;
	}

	public void siguienteFase() {
		fase ++;
	}
	
	public int getAccionesDisponibles() {
		return accionesDisponibles;
	}
	
	public int getAccionesTotales(int id) {
		return gestAcciones.getNumeroAcciones(id);
	}
	
}
