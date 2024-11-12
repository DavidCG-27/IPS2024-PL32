package ips.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import ips.model.Campaña;
import ips.util.Database;

public class GestionCampañas {
	private static final String SQL_INSERT_CAMPAÑAS = "INSERT INTO Campañas "
			+ "(acciones_totales, acciones_disponibles, fase_actual, estado) VALUES (?, ?, ?, ?)";
	
	private static final String SQL_TERMINAR_CAMPAÑA = "update campañas set "
			+ " estado = 0 where id = ?";
	
	private static final String SQL_EXISTE_CAMPAÑA = "select * from campañas "
			+ " where estado = 1";

	private static final String SQL_INSERT_PRECAMPAÑAS = "INSERT INTO Precampañas "
			+ "(campaña_id, accionista_id, acciones_restantes) VALUES (?, ?, ?)";
	
	private static final String SQL_FIND_PRECAMPAÑAS = "select acciones_restantes from precampañas"
			+ " where campaña_id = ? and accionista_id = ?";
	
	private static final String SQL_RESTAR_ACCIONES = "update campañas set "
			+ "acciones_disponibles = ? where id = ?";
	
	private static final String SQL_RESTAR_ACCIONES_PRECAMPAÑA = "update precampañas set "
			+ "acciones_restantes = acciones_restantes - ? where id = ?";
	
	private static final String SQL_UPDATE_FASE = "update campañas set "
			+ " fase_actual = ? where id = ?";
	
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
			pst.setInt(4, 1);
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

	public void terminarCamapaña(int id) {
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_TERMINAR_CAMPAÑA);			
			pst.setInt(1, id);
			pst.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
	}

	public Campaña existeCampaña() {
		Connection con = null;
		Statement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.createStatement();
			rs = pst.executeQuery(SQL_EXISTE_CAMPAÑA);
			if (rs.next()) {
				return new Campaña(rs.getInt("id"), rs.getInt("acciones_totales"), 
						rs.getInt("acciones_disponibles"), rs.getInt("fase_actual"));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
		return null;
	}

	public int crearPrecampaña(int id, int accionistaId, int total) {
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_INSERT_PRECAMPAÑAS, 
					PreparedStatement.RETURN_GENERATED_KEYS);			
			pst.setInt(1, id);
			pst.setInt(2, accionistaId);
			pst.setInt(3, total);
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

	public int findPrecampaña(int campañaId, int accionistaId) {
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_FIND_PRECAMPAÑAS);			
			pst.setInt(1, campañaId);
			pst.setInt(2, accionistaId);
			rs = pst.executeQuery();
			if (rs.next()) {
                return rs.getInt(1);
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

	public void restarAcciones(int accionesDisponibles, int id) {
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_RESTAR_ACCIONES);			
			pst.setInt(1, accionesDisponibles);
			pst.setInt(2, id);
			pst.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
	}

	public void restarAccionesPrecampaña(int id, int total) {
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_RESTAR_ACCIONES_PRECAMPAÑA);			
			pst.setInt(1, total);
			pst.setInt(2, id);
			pst.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
	}

	public void updateFase(int id, int fase) {
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_UPDATE_FASE);			
			pst.setInt(1, fase);
			pst.setInt(2, id);
			pst.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
	}

	public int existePreCampaña(int campañaId, int accionistaId) {
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_FIND_PRECAMPAÑAS);			
			pst.setInt(1, accionistaId);
			rs = pst.executeQuery();
			if (rs.next()) {
                return rs.getInt(1);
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
