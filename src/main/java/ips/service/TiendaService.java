package ips.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import ips.model.Merchandising;
import ips.model.Merchandising.TipoProducto;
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
	
	private Merchandising buscarCesta(int id) {
		for (Merchandising m: cesta) {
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
	
	public double getPrecioProductoCesta(int id) {
		Merchandising m = buscarCesta(id);
		return ventas.get(id) * m.getPrecio();
	}
	
	public void actualizarVenta(int id, int unidades) {
		ventas.put(id, ventas.get(id) + unidades);
	}
	
	public double getPrecioTotal() {
		double precio = 0;
		for(int key: ventas.keySet()) {
			precio += ventas.get(key) * buscarCesta(key).getPrecio();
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
		cesta.remove(buscarCesta(id));
		ventas.remove(id);
	}


	public void facturaMerch(int id_factura) {
		if (id_factura != -1) {
			gestMerch.insertVentasMerch(ventas, id_factura);
		}
	}

	public String getCompraString() {
		String cadena = "Resumen de la compra: \n";
		String precioTotalProducto;
		String precioProducto;
		for (Merchandising m: cesta) {
			precioTotalProducto = String.format("%.2f", ventas.get(m.getId()) * m.getPrecio());
			precioProducto = String.format("%.2f", m.getPrecio());
			cadena += "Producto: " + m.getNombre() + " > Unidades: " + ventas.get(m.getId())
			+ " > Precio individual: " + precioProducto + " > Precio total: " + precioTotalProducto +"\n";
		}
		String precioTotal = String.format("%.2f", getPrecioTotal());
		cadena += "Precio Factura total: " + precioTotal;
		return cadena;
	}

	public List<Merchandising> filtro(String filtro) {
		List<Merchandising> filtroProductos = new ArrayList<Merchandising>();
		switch (filtro) {
		case "Todos":
			filtroProductos = gestMerch.getMerchandising();
			productos = filtroProductos;
			break;
		case "Camisetas":
			filtroProductos = gestMerch.getMerchandisingFiltro(TipoProducto.CAMISETAS);
			productos = filtroProductos;
			break;
		case "Pantalones":
			filtroProductos = gestMerch.getMerchandisingFiltro(TipoProducto.PANTALONES);
			productos = filtroProductos;
			break;
		case "Medias":
			filtroProductos = gestMerch.getMerchandisingFiltro(TipoProducto.MEDIAS);
			productos = filtroProductos;
			break;
		case "Mochilas":
			filtroProductos = gestMerch.getMerchandisingFiltro(TipoProducto.MOCHILAS);
			productos = filtroProductos;
			break;
		case "Bufandas":
			filtroProductos = gestMerch.getMerchandisingFiltro(TipoProducto.BUFANDAS);
			productos = filtroProductos;
			break;
		default:
			filtroProductos = gestMerch.getMerchandising();
			productos = filtroProductos;
			break;
		}
		return filtroProductos;		
	}

	public void inicializarListas() {
		productos = gestMerch.getMerchandising();
		ventas.clear();
		cesta.clear();
	}

	
}
