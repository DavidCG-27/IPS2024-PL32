package ips.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

import ips.util.Database;
import ips.util.LoggerUtil;

public class GestionLesion {
	private static final String SQL_INSERT_LESION = 
			"insert into lesion (jugador_id, lugar, tipo, tiempo, fecha) "
			+ " values (?, ?, ?, ?, ?)";	
	
	private static Database db = new Database();

	
	public void insertLesion(int jugador_id, String lugar, String tipo, int tiempo) {

		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_INSERT_LESION);
			pst.setInt(1,jugador_id);
			pst.setString(2, lugar);
			pst.setString(3, tipo);
			pst.setInt(4, tiempo);
			pst.setDate(5, java.sql.Date.valueOf(LocalDate.now()));
			pst.executeUpdate();
			LoggerUtil.getInstance().logEscritura("Lesion", "Añade la lesion de tipo "+tipo+" al jugador con id "+jugador_id);
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
	}
}
