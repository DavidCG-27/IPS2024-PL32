package ips.service;

import java.util.List;

import ips.model.Factura;
import ips.repository.GestionVentas;

public class EconomiaService {
	public static final int INGRESOS = 0;
	public static final int VENTAS = 1;
	public static final int TOTAL = 2;
	
	private GestionVentas gestVentas = new GestionVentas();
	
	public void crearGrafico(int modo) {
		
		switch(modo) {
		case INGRESOS:
			
		}
		
	}

	public List<Factura> getFacturas() {
		return gestVentas.getFacturas();
	}
	
}
