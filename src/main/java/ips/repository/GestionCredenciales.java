package ips.repository;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import ips.model.Credenciales;
import ips.util.Database;

public class GestionCredenciales {

    private static Database db = new Database();

    public boolean aniadirCredenciales(String usuario, String contrasena, String rol) {
        String sentencia = "INSERT INTO Credenciales (usuario, contrasena, rol) VALUES (?, ?, ?)";
        try (Connection con = db.getConnection(); 
             PreparedStatement pst = con.prepareStatement(sentencia)) {
            
            String contrasenaHasheada = hashContrasena(contrasena);
            
            pst.setString(1, usuario);
            pst.setString(2, contrasenaHasheada);
            pst.setString(3, rol);
            
            pst.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public Credenciales findCredenciales(String usuario, String contrasena) {
        String sentencia = "SELECT rol, contrasena FROM Credenciales WHERE usuario = ?";
        try (Connection con = db.getConnection(); 
             PreparedStatement pst = con.prepareStatement(sentencia)) {
            
            pst.setString(1, usuario);
            ResultSet rs = pst.executeQuery();
            
            if (rs.next()) {
                String rol = rs.getString("rol");
                String contrasenaGuardada = rs.getString("contrasena");
                
                if (verificarContrasena(contrasena, contrasenaGuardada)) {
                    return new Credenciales(usuario, contrasena, rol);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;  
    }

    public boolean existeUsuario(String usuario) {
        String sentencia = "SELECT * FROM Credenciales WHERE usuario = ?";
        try (Connection con = db.getConnection(); 
             PreparedStatement pst = con.prepareStatement(sentencia)) {
            
            pst.setString(1, usuario);
            ResultSet rs = pst.executeQuery();
            
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;  
    }
    
    private boolean verificarContrasena(String contrasenaIngresada, String contrasenaGuardada) {
        String contrasenaHasheada = hashContrasena(contrasenaIngresada);
        return contrasenaGuardada.equals(contrasenaHasheada);
    }
    
    private String hashContrasena(String contrasena) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(contrasena.getBytes());
            return bytesToHex(hash);
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return null;
        }
    }

    private String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }
}
