package ips.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ips.model.Equipo;
import ips.model.Partido;
import ips.repository.GestionEquipos;
import ips.repository.GestionPartidos;

public class PartidosService {
	
	private GestionPartidos repoPartidos;
	private GestionEquipos repoEquipos;
	private List<Partido> partidos = new ArrayList<>();
	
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
			partidos.add(new Partido(local, visitante, LocalDate.parse(data.get(0)),data.get(1)+"-"+data.get(2)));
		}
		return partidos;
	}

}
