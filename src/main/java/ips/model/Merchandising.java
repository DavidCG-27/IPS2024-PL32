package ips.model;

public class Merchandising {
	private int id;
	private String nombre;
	private double precio;
	private TipoProducto tipo;
	
	
	
	public Merchandising(int id, String nombre, double precio, TipoProducto tipo) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.precio = precio;
		this.tipo = tipo;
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
