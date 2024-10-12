package ips.service;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;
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
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        String fechaFormateada = fechaHoy.format(formatter);
        return gestVentas.insertFactura(precio, fechaFormateada, "MERCHANDISING");
        
	}
	
	public int finalizarReserva(double precio) {
		LocalDate fechaHoy = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        String fechaFormateada = fechaHoy.format(formatter);
        return gestVentas.insertFactura(precio, fechaFormateada, "INSTALACION");
        
	}

	public List<Factura> getFacturas() {
		return facturas;
	}

	public List<Factura> getFacturas(Date inicio, Date fin) {
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
        String fechaIncio = dateFormat.format(inicio);
        String fechaFin = dateFormat.format(fin);
        return gestVentas.getFacturas(fechaIncio, fechaFin);
	}

}
