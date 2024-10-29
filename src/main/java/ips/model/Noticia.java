package ips.model;

import ips.util.Util;

public class Noticia {
	
	private int id;
	private String titulo;
	private String contenido;
	private String imagen;
	
	public Noticia(int id, String titulo, String contenido, String imagen) {
		if(Util.vacioOBlanco(imagen) || Util.vacioOBlanco(titulo) || Util.vacioOBlanco(contenido) || id<0)
			throw new IllegalArgumentException();
		this.id = id;
		this.titulo = titulo;
		this.contenido = contenido;
		this.imagen = imagen;
	}
	
	public Noticia(int id, String titulo, String contenido) {
		this(id,titulo,contenido,"Not image");
	}
	
	private int getId() {
		return id;
	}

	private String getTitulo() {
		return titulo;
	}

	private String getContenido() {
		return contenido;
	}

	private String getImagen() {
		return imagen;
	}

	public boolean tieneImagen() {
		return imagen.equals("Not image");
	}

	
	@Override
	public String toString() {
		return getId()+";"+getTitulo()+";"+getContenido()+";"+getImagen();
	}
	
	
}
