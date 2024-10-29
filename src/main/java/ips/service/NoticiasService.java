package ips.service;

import java.util.ArrayList;
import java.util.List;

import ips.model.Noticia;
import ips.repository.GestionNoticias;

public class NoticiasService {
	
	private GestionNoticias gest = new GestionNoticias();
	
	public List<String[]> getNoticias(){
		List<String[]> result = new ArrayList<>();
		List<Noticia> noticias = gest.getNoticias();
		for(Noticia n : noticias) {
			result.add(n.toString().split(";"));
		}
		return result;
	}
	
}
