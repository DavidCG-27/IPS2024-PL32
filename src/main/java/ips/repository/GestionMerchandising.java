package ips.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import ips.model.Merchandising;
import ips.model.Merchandising.TipoProducto;
import ips.util.Database;

public class GestionMerchandising {
	private static Database db = new Database();
	private static final String SQL_SELECT = "Select * from Merchandising";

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
		            Merchandising m = new Merchandising(id, nombre, precio, tipo);
		            productos.add(m);    
			}
			return productos;
		} catch (SQLException e) {
			e.printStackTrace();
		} 
		return productos;
	}
}
