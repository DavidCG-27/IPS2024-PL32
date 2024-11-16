package ips.model;

public class Equipo {
    private int idEquipo;
    private String nombre;
    private boolean esProfesional;
    private Boolean esPrimerEquipo; 
    private String categoria; 
    private int idPrimerEntrenador;
    private int idSegundoEntrenador;

    public Equipo(int idEquipo, String nombre, boolean esProfesional, Boolean esPrimerEquipo,
                  String categoria, int idPrimerEntrenador, int idSegundoEntrenador) {
        this.idEquipo = idEquipo;
        this.nombre = nombre;
        this.esProfesional = esProfesional;
        this.esPrimerEquipo = esPrimerEquipo;
        this.categoria = categoria;
        this.idPrimerEntrenador = idPrimerEntrenador;
        this.idSegundoEntrenador = idSegundoEntrenador;
    }

    public Equipo(String nombre, boolean esProfesional, Boolean esPrimerEquipo,
                  String categoria, int idPrimerEntrenador, int idSegundoEntrenador) {
        this(0, nombre, esProfesional, esPrimerEquipo, categoria, idPrimerEntrenador, idSegundoEntrenador);
    }

    public int getIdEquipo() {
        return idEquipo;
    }

    public void setIdEquipo(int idEquipo) {
        this.idEquipo = idEquipo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public boolean isEsProfesional() {
        return esProfesional;
    }

    public void setEsProfesional(boolean esProfesional) {
        this.esProfesional = esProfesional;
    }

    public Boolean getEsPrimerEquipo() {
        return esPrimerEquipo;
    }

    public void setEsPrimerEquipo(Boolean esPrimerEquipo) {
        this.esPrimerEquipo = esPrimerEquipo;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public int getIdPrimerEntrenador() {
        return idPrimerEntrenador;
    }

    public void setIdPrimerEntrenador(int idPrimerEntrenador) {
        this.idPrimerEntrenador = idPrimerEntrenador;
    }

    public int getIdSegundoEntrenador() {
        return idSegundoEntrenador;
    }

    public void setIdSegundoEntrenador(int idSegundoEntrenador) {
        this.idSegundoEntrenador = idSegundoEntrenador;
    }

    @Override
    public String toString() {
        return "Equipo{" +
                "idEquipo=" + idEquipo +
                ", nombre='" + nombre + '\'' +
                ", esProfesional=" + esProfesional +
                ", esPrimerEquipo=" + esPrimerEquipo +
                ", categoria='" + categoria + '\'' +
                ", idPrimerEntrenador=" + idPrimerEntrenador +
                ", idSegundoEntrenador=" + idSegundoEntrenador +
                '}';
    }
}
