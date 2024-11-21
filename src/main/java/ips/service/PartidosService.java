package ips.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ips.model.Equipo;
import ips.model.Jugador;
import ips.model.Partido;
import ips.repository.GestionEntrenamientos;
import ips.repository.GestionEquipos;
import ips.repository.GestionLesion;
import ips.repository.GestionPartidos;

public class PartidosService {
	
	private GestionPartidos repoPartidos;
	private GestionEquipos repoEquipos;
	private GestionLesion repoLesion;
	private GestionEntrenamientos repoEntrenamientos;
	private List<Partido> partidos = new ArrayList<>();
	private List<Jugador> jugadoresRegistrado = new ArrayList<Jugador>();
	private Partido partidoSeleccionado;
	private Jugador jugadorSeleccionado;
	private List<String[]> entrenos = new ArrayList<String[]>();
	
	public PartidosService() {
		repoPartidos = new GestionPartidos();
		repoEquipos = new GestionEquipos();
		repoEntrenamientos = new GestionEntrenamientos();
		repoLesion = new GestionLesion();
	}
	
	public List<Partido> getPartidosDisputados(){
		partidos.clear();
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
		this.jugadorSeleccionado = partidoSeleccionado
				.getEquipoLocal()
				.getJugadores()
				.get(filaSeleccionada);
		return jugadorSeleccionado;
	}
	
	public Jugador jugadorLesion(int filaSeleccionada) {
		return jugadorSeleccionado = partidos.get(0)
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
	
	public List<Jugador> getJugadores(){
		return repoEquipos.getJugadoresByEquipoId(1);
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
	
	public List<String[]> getEntrenos(){
		return entrenos;
	}
	
	public List<String[]> entrenamientos(){
		List<String[]> ids = repoEntrenamientos.getEntrenamientos();
		for (String[] id: ids) {
			String[] entreno = new String[4];
			List<String> fechaYhora = repoEntrenamientos.getHorario(id[0]);
			entreno[0] = repoEquipos.getEquipoLocalByPartidoId(Integer.parseInt(id[1])).getNombre();
			entreno[1] = repoEntrenamientos.getInstalacion(id[2]);
			entreno[2] = fechaYhora.get(0);
			entreno[3] = fechaYhora.get(1);
			entrenos.add(entreno);
		}
		return entrenos;
	}

	public void inicializar() {
		partidos.clear();
		jugadoresRegistrado.clear();
		partidoSeleccionado = null;
		jugadorSeleccionado = null;
		entrenos.clear();
	}


	public void grabarLesion(String lugar, int tiempo, String tipo) {
		repoLesion.insertLesion(jugadorSeleccionado.getId(), lugar, tipo, tiempo);
	}

	public boolean insertarEvento(int minuto, String evento) {
		int partido_id = partidoSeleccionado.getId();
		int jugador_id = jugadorSeleccionado.getId();
		int estadisticasId = repoPartidos.getEstadisticas(jugador_id, partido_id);
		int minutosTotales = repoPartidos.getMinutosTotales(jugador_id, partido_id);
		int minutoIncial = repoPartidos.getEventoMinuto(estadisticasId);
		if (minutosTotales > minuto - minutoIncial) {
			repoPartidos.insertarEvento(estadisticasId, evento, minuto);
			return true;
		} else {
			return false;
		}
	}

	public void registrarMinutos(int minutos) {
		int partido_id = partidoSeleccionado.getId();
		int jugador_id = jugadorSeleccionado.getId();
		repoPartidos.insertarEstadisticas(jugador_id, partido_id, minutos);
	}

}
