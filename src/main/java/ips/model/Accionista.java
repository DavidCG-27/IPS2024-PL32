package ips.model;

public class Accionista {
	
	private int id = -1;
	private int precampañaId;
	private int acciones_totales;
	private int estado = 0;
	
	public Accionista(int id) {
		super();
		this.id = id;
	}
	
	public void cambiarEstado(int estado) {
		this.estado = estado;
	}

	public void setAccionesTotales(int acciones) {
		this.acciones_totales = acciones;
	}

	public int getId() {
		return id;
	}

	public int getAccionesTotales() {
		return acciones_totales;
	}
	
	public void setPrecampaña(int id) {
		this.precampañaId = id;
	}
	
	public int getPrecampaña() {
		return this.precampañaId;
	}
	
	public int getEstado() {
		return estado;
	}
}
