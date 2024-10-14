package ips.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import ips.model.Factura;
import ips.model.Factura.Concepto;
import ips.util.Database;

public class GestionVentas {
	private static final String SQL_INSERT_FACTURAS = "INSERT INTO Facturas "
			+ "(importe, fecha_venta, concepto) VALUES (?, ?, ?)";
	private static final String SQL_FINDALL = "select * from facturas";
	private static final String SQL_FIND_BY_DATES = "SELECT * "
			+ " FROM facturas "
			+ " WHERE fecha_venta BETWEEN ? AND ?";
	private static final String SQL_FIND_MERCH_IDS = "Select merch_id, cantidad from VentasMerchandising"
			+ " where factura_id = ?";
	private static final String SQL_FIND_MERCH_BY_ID = "Select nombre, precio from Merchandising"
			+ " where id = ?";
	private static Database db = new Database();
 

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
	
	public List<Factura> getFacturas() {
		try (Connection con = DriverManager.getConnection(db.getUrl());){
            PreparedStatement pstmtFactura = con.prepareStatement(SQL_FINDALL);
            List<Factura> facturas = new ArrayList<Factura>();
            ResultSet rs = pstmtFactura.executeQuery();
            while(rs.next()) {
            	int id = rs.getInt("id");
		        double importe = rs.getDouble("importe");
		        String fecha = rs.getString("fecha_venta");
		        Concepto concepto = Concepto.valueOf(rs.getString("concepto").toUpperCase());
		        facturas.add(new Factura(id, importe, fecha, concepto));
            }
            return facturas;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	public List<Factura> getFacturas(String fechaIncio, String fechaFin) {
		try (Connection con = DriverManager.getConnection(db.getUrl());){
            PreparedStatement pstmtFactura = con.prepareStatement(SQL_FIND_BY_DATES);
            pstmtFactura.setString(1, fechaIncio);
            pstmtFactura.setString(2, fechaFin);
            List<Factura> facturas = new ArrayList<Factura>();
            ResultSet rs = pstmtFactura.executeQuery();
            while(rs.next()) {
            	int id = rs.getInt("id");
		        double importe = rs.getDouble("importe");
		        String fecha = rs.getString("fecha_venta");
		        Concepto concepto = Concepto.valueOf(rs.getString("concepto").toUpperCase());
		        facturas.add(new Factura(id, importe, fecha, concepto));
            }
            return facturas;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	public List<Object[]> getVentasMerch(int id) {
		try (Connection con = DriverManager.getConnection(db.getUrl());){
            PreparedStatement pstmtFactura = con.prepareStatement(SQL_FIND_MERCH_IDS);
            pstmtFactura.setString(1, String.valueOf(id));
            List<Object[]> facturas = new ArrayList<Object[]>();
            ResultSet rs = pstmtFactura.executeQuery();
            while(rs.next()) {
            	int merch_id = rs.getInt(1);
            	int unidades = rs.getInt(2);
            	String nombre = "";
            	Double precio = 0.0;
            	PreparedStatement pst = con.prepareStatement(SQL_FIND_MERCH_BY_ID);
            	pst.setInt(1, merch_id);
                ResultSet rs2 = pst.executeQuery();
                while(rs2.next()) {
                	nombre = rs2.getString(1);
                	precio = rs2.getDouble(2);
                }
                facturas.add(new Object[]{nombre, unidades, precio, precio*unidades});
            }
            return facturas;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;		
	}
	
	
}
