package ips.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import ips.model.Merchandising;
import ips.model.Merchandising.TipoProducto;
import ips.util.Database;

public class GestionMerchandising {
	private static Database db = new Database();
	private static final String SQL_SELECT = "Select * from Merchandising";
	private static final String SQL_INSERT_FACTURAS = "INSERT INTO Facturas "
			+ "(importe, fecha_venta, concepto) VALUES (?, ?, ?)";
	private static final String SQL_INSERT_VENTAS_MERCH = "INSERT INTO "
			+ "VentasMerchandising (factura_id, merch_id, cantidad) VALUES (?, ?, ?)";
	
	public List<Merchandising> getMerchandising() {
		List<Merchandising> productos = new ArrayList<>();
		try(Connection con = DriverManager.getConnection(db.getUrl());
				Statement st = con.createStatement();
				ResultSet rs = st.executeQuery(SQL_SELECT);){
			while(rs.next()) {
				 int id = rs.getInt("id");
		         String nombre = rs.getString("nombre");
		         double precio = rs.getDouble("precio");
		         TipoProducto tipo = TipoProducto.valueOf(rs.getString("tipo").toUpperCase());
		         productos.add(new Merchandising(id, nombre, tipo, precio));    
			}
			return productos;
		} catch (SQLException e) {
			e.printStackTrace();
		} 
		return productos;
	}

	public int insertFactura(double precioTotal, String fechaFormateada, String concepto) {
		try (Connection con = DriverManager.getConnection(db.getUrl());){
            PreparedStatement pstmtFactura = con.prepareStatement(
            		SQL_INSERT_FACTURAS, PreparedStatement.RETURN_GENERATED_KEYS);
            pstmtFactura.setDouble(1, precioTotal);
            pstmtFactura.setString(2, fechaFormateada);
            pstmtFactura.setString(3, concepto);
            pstmtFactura.executeUpdate();
            
            ResultSet generatedKeys = pstmtFactura.getGeneratedKeys();
            if (generatedKeys.next()) {
                return generatedKeys.getInt(1);
                 
            }

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return -1;
	}

	public void insertVentasMerch(Map<Integer, Integer> ventas, int id_factura) {
		try (Connection con = DriverManager.getConnection(db.getUrl());){
            PreparedStatement pst = con.prepareStatement(SQL_INSERT_VENTAS_MERCH);
            for(int id_merch: ventas.keySet()) {
            	pst.setInt(1, id_factura);
            	pst.setInt(2, id_merch);
            	pst.setInt(3, ventas.get(id_merch));
            	pst.executeUpdate();
            }
          
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
