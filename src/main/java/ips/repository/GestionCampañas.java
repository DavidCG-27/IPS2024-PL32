package ips.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import ips.util.Database;

public class GestionCampañas {
	private static final String SQL_INSERT_CAMPAÑAS = "INSERT INTO Campañas "
			+ "(acciones_totales, acciones_disponibles, fase_actual) VALUES (?, ?, ?)";

	private static Database db = new Database();
	
	public int insertCampaña(int fase, int acciones) {
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_INSERT_CAMPAÑAS, 
					PreparedStatement.RETURN_GENERATED_KEYS);			
			pst.setInt(1, acciones);
			pst.setInt(2, acciones);
			pst.setInt(3, fase);
			pst.executeUpdate();
			ResultSet generatedKeys = pst.getGeneratedKeys();
			if (generatedKeys.next()) {
                return generatedKeys.getInt(1);
            }
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
		return -1;
	}

}
