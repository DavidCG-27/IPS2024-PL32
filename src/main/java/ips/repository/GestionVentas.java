package ips.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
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
	
	
}
