package ips.service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import ips.model.Merchandising;

import ips.repository.GestionMerchandising;
import ips.util.Database;

public class TiendaService {

	private GestionMerchandising gestMerch;
	private Database db;
	private List<Merchandising> productos;
	private List<Merchandising> cesta;
	private Map<Integer, Integer> ventas;
	
	public TiendaService() {
		this.db=new Database();
		this.db.createDatabase(false);
		db.loadDatabase();
		this.gestMerch = new GestionMerchandising();
		productos = gestMerch.getMerchandising();
		cesta = new ArrayList<Merchandising>();
		ventas = new HashMap<Integer, Integer>();
	}
	
	public List<Merchandising> getMerchandising(){
		return productos;
	}
	
	public Map<Integer, Integer> getVentas(){
		return ventas;
	}
	
	public double calculaPrecio(int id, double unidades) {
		Merchandising p = buscarProducto(id);
		if (p != null) {
			return p.getPrecio() * unidades;
		}
		return 0;
	}
	
	private Merchandising buscarProducto(int id) {
		for (Merchandising m: productos) {
			if (m.getId() == id) {
				return m;
			}
		}
		return null;
	}

	public void nuevaVenta(int id, int unidades) {
		ventas.put(id, unidades);
		cesta.add(buscarProducto(id));
	}
	
	public boolean contieneId(int id) {
		return ventas.containsKey(id);
	}
	
	public int getUnidades(int id) {
		return ventas.get(id);
	}

	public int getIndexFilaCesta(int id) {
		int fila = 0;
		for (Merchandising c: cesta) {
			if (c.getId() == id) {
				break;
			}
			fila++;
		}		
		return fila;
	}
	
	public double getPrecioProducto(int id) {
		Merchandising m = buscarProducto(id);
		return ventas.get(m.getId()) * m.getPrecio();
	}
	
	public void actualizarVenta(int id, int unidades) {
		ventas.put(id, ventas.get(id) + unidades);
	}
	
	public double getPrecioTotal() {
		double precio = 0;
		for(int key: ventas.keySet()) {
			precio += ventas.get(key) * buscarProducto(key).getPrecio();
		}
		return precio;
	}
	
	public Merchandising getProductosFila(int fila) {
		int i = 0;
		for(Merchandising m: productos) {
			if (i == fila) {
				return m;
			}
			i++;
		}
		return null;
	}
	
	public Merchandising getCestasFila(int fila) {
		int i = 0;
		for(Merchandising m: cesta) {
			if (i == fila) {
				return m;
			}
			i++;
		}
		return null;
	}
	
	public void eliminarVenta(int id) {
		cesta.remove(buscarProducto(id));
		ventas.remove(id);
	}

	public void finalizarCompra() {
		LocalDate fechaHoy = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String fechaFormateada = fechaHoy.format(formatter);
		int id_factura = gestMerch.insertFactura(getPrecioTotal(), fechaFormateada, "MERCHANDISING");
		facturaMerch(id_factura);
	}

	private void facturaMerch(int id_factura) {
		gestMerch.insertVentasMerch(ventas, id_factura);
	}

	
}
