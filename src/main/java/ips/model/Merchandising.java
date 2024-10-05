package ips.model;

public class Merchandising {
	private int id;
	private String nombre;
	private TipoProducto tipo;
	private double precio;
	
	
	
	
	public Merchandising(int id, String nombre, TipoProducto tipo, double precio) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.tipo = tipo;
		this.precio = precio;
	}

	
	public int getId() {
		return id;
	}




	public String getNombre() {
		return nombre;
	}




	public double getPrecio() {
		return precio;
	}




	public TipoProducto getTipo() {
		return tipo;
	}




	public enum TipoProducto {
	    CAMISETAS, PANTALONES, MEDIAS, MOCHILAS, BUFANDAS
	}


}
