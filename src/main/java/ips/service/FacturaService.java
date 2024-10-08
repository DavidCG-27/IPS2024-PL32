package ips.service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import ips.model.Factura;
import ips.repository.GestionVentas;

public class FacturaService {
	private GestionVentas gestVentas;
	private List<Factura> facturas;
	
	public FacturaService() {
		this.gestVentas = new GestionVentas();
		facturas = gestVentas.getFacturas();
	}

	public int finalizarCompra(double precio) {
		LocalDate fechaHoy = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String fechaFormateada = fechaHoy.format(formatter);
        return gestVentas.insertFactura(precio, fechaFormateada, "MERCHANDISING");
        
	}

	public List<Factura> getFacturas() {
		return gestVentas.getFacturas();
	}

}
