package ips.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ips.model.Equipo;
import ips.model.Jugador;
import ips.model.Partido;
import ips.repository.GestionEquipos;
import ips.repository.GestionPartidos;

public class PartidosService {
	
	private GestionPartidos repoPartidos;
	private GestionEquipos repoEquipos;
	private List<Partido> partidos = new ArrayList<>();
	private List<Jugador> jugadoresRegistrado = new ArrayList<Jugador>();
	private Partido partidoSeleccionado;
	private Jugador jugadorSeleccionado;
	
	public PartidosService() {
		repoPartidos = new GestionPartidos();
		repoEquipos = new GestionEquipos();
	}
	
	public List<Partido> getPartidosDisputados(){
		List<Integer> partidosDisputados = repoPartidos.getPartidosDisputados();
		for (Integer id : partidosDisputados) {
			Equipo local = repoEquipos.getEquipoLocalByPartidoId(id);
			Equipo visitante = repoEquipos.getEquipoVisitanteByPartiodId(id);
			local.setJugadores(repoEquipos.getJugadoresByEquipoId(local.getIdEquipo()));
			List<String> data = repoPartidos.getPartidosFechaHora(id);
			partidos.add(new Partido(id,local, visitante, LocalDate.parse(data.get(2)),data.get(0)+"-"+data.get(1)));
		}
		return partidos;
	}

	public Partido partidoSeleccionado(int filaSeleccionada) {
		return partidoSeleccionado = partidos.get(filaSeleccionada);
	}

	public void grabarResultado(int local, int visitante) {
		partidoSeleccionado.setResultado(local + " a " + visitante);
	}

	public Jugador jugadorSeleccionado(int filaSeleccionada) {
		return jugadorSeleccionado = partidoSeleccionado
				.getEquipoLocal()
				.getJugadores()
				.get(filaSeleccionada);
	}
	
	public Jugador getJugadorSeleccionado() {
		return jugadorSeleccionado;
	}
	
	public int golesEquipo() {
		int goles = 0;
		for (Jugador j: jugadoresRegistrado) {
			goles += j.getGoles();
		}
		return goles;
	}

	public void jugadorRegistrado() {
		if (estaJugador(jugadorSeleccionado) != -1) {
			Jugador j = eliminar(jugadorSeleccionado.getDni());
			if (j!=null) {
				jugadoresRegistrado.remove(j);
			}
			jugadoresRegistrado.add(jugadorSeleccionado);
		} else {
			jugadoresRegistrado.add(jugadorSeleccionado);
		}
	}
	
	private Jugador eliminar(String dni) {
		for (Jugador j: jugadoresRegistrado) {
			if (j.getDni().equals(dni)) {
				return j;
			}
		}
		return null;
	}

	public int estaJugador(Jugador jugador) {
		int i = 0;
		for(Jugador j: jugadoresRegistrado) {
			if (j.getDni().equals(jugador.getDni())) {
				return i;
			}
			i++;
		}
		return -1;
	}

	public Partido getPartidoSeleccionado() {
		return partidoSeleccionado;
	}

	public void grabarEstadisticas() {
		repoPartidos.grabarResultado(partidoSeleccionado.getId(),partidoSeleccionado.getResultado());
		repoEquipos.grabarJugadores(partidoSeleccionado.getId(), jugadoresRegistrado);
	}

	public String getCronica() {
		String cadena =  "Resultado: " + partidoSeleccionado.getResultado();
		for (Jugador j: jugadoresRegistrado) {
			cadena += "\n";
			cadena += "	-" + j.getNombre() + " " + j.getApellido(); 
			if (j.getGoles() != 0) {
				cadena += "\n";
				cadena += "		Goles:" + j.getGoles();
			}
			if (j.getAsistencias() > 0) {
				cadena += "\n";
				cadena += "		Asistencias:" + j.getAsistencias();
			}
			if (j.getMinutos() > 0) {
				cadena += "\n";
				cadena += "		Minutos:" + j.getMinutos();
			}
			if (j.getAmarillas() > 0) {
				cadena += "		Amarillas:" + j.getAmarillas();
				cadena += "\n";
			}
			if (j.getRojas() > 0) {
				cadena += "		Rojas:" + j.getRojas();
				cadena += "\n";
			}
			if (j.getFaltasProvocadas() > 0) {
				cadena += "\n";
				cadena += "		Faltas provocadas:" + j.getFaltasProvocadas();
			}
			if (j.getFaltasRecibidas() > 0) {
				cadena += "\n";
				cadena += "		Faltas recibidas:" + j.getFaltasRecibidas();
			}
		}
		return cadena;
	}

	public void inicializar() {
		partidos.clear();
		jugadoresRegistrado.clear();
		partidoSeleccionado = null;
		jugadorSeleccionado = null;
	}

	public void insertarEvento(int minuto, String string) {
		// TODO Auto-generated method stub
		
	}

}
