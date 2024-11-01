package ips.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import ips.util.Database;

public class GestionAcciones {
	private static final String SQL_FIND_ACCIONES = "select id from acciones "
			+ " WHERE accionista_id = 1 LIMIT ?";	
	private static final String SQL_COUNT_ACCIONES = "Select count(*) from acciones where "
			+ " accionista_id = ?";
	private static final String SQL_UPDATE_ACCIONES_CAMPAÑA = "update acciones set "
			+ " campaña_id = ? where id = ?";
	 
	private static Database db = new Database();

	public List<Integer> findAcciones(int id, int acciones) {
		List<Integer> ids = new ArrayList<>();
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_FIND_ACCIONES);			
			pst.setInt(1, acciones);
			rs = pst.executeQuery();
			while (rs.next()) {
				ids.add(rs.getInt("id"));
			}
			return ids;
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
		return ids;
	}

	public int getNumeroAcciones(int id) {
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_COUNT_ACCIONES);			
			pst.setInt(1, id);
			rs = pst.executeQuery();
            return rs.getInt(1);
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
		return 0;
	}

	public void linkCampaña(List<Integer> ids, int campaña_id) {
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_UPDATE_ACCIONES_CAMPAÑA);			
			for (Integer id: ids) {
				pst.setInt(1, campaña_id);
				pst.setInt(2, id);
				pst.executeUpdate();
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
	}
	
	

}
