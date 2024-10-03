

package ips.model;

public class Equipo {
	private String id_equipo;
	private String nombre_equipo;
	private boolean es_profesional;
	private boolean es_primer_equipo;
	private String categoria;
	private String id_primer_entrenador;
	private String id_segundo_entrenador;

	public Equipo(String id, String nombre, boolean profesional, boolean primer, String categoria,
			String id_primer_ent, String id_segundo_ent) {
		this.id_equipo = id;
		this.nombre_equipo = nombre;
		this.es_profesional = profesional;
		this.es_primer_equipo = primer;
		this.categoria = categoria;
		this.id_primer_entrenador = id_primer_ent;
		this.id_segundo_entrenador = id_segundo_ent;
	}
}
