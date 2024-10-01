package ips.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import ips.model.DemoJdbc;
import ips.model.Merchandising;
import ips.model.Merchandising.TipoProducto;

public class GestionMerchandising {

	public List<Merchandising> getMerchandising() {
		String query = "Select * from Merchandising";
		Connection con = null;
		Statement st = null;
		ResultSet rs = null;
		List<Merchandising> productos = new ArrayList<>();
		try {
			con = DriverManager.getConnection(DemoJdbc.URL);
			st = con.createStatement();
			rs = st.executeQuery(query);
			
			while(rs.next()) {
				 int id = rs.getInt("id");
		            String nombre = rs.getString("nombre");
		            double precio = rs.getDouble("precio");
		            TipoProducto tipo = TipoProducto.valueOf(rs.getString("tipo").toUpperCase());
		            Merchandising m = new Merchandising(id, nombre, precio, tipo);
		            productos.add(m);
		            
			}
			return productos;
		} catch (SQLException e) {
		} finally {
			// Cerramos las conexiones
			try {
				if (rs != null)
					rs.close();
				if(st != null) {
					st.close();
				}
				if (con != null)
					con.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return productos;
	}
}
