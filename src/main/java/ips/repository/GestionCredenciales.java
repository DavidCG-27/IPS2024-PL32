package ips.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import ips.model.Credenciales;
import ips.util.Database;

public class GestionCredenciales {

    private static Database db = new Database();
    
    /**
     * Añade unas credenciales a la base de datos.
     * 
     * @param usuario, el nombre de usuario del usuario.
     * @param contrasena, la contrasena para poder acceder.
     * @param rol, el rol asociado al usuario.
     * @return true si se añadió correctamente o false en caso contrario.
     */
    public boolean aniadirCredenciales(String usuario, String contrasena, String rol) {
        String sentencia = "INSERT INTO Credenciales (usuario, contrasena, rol) VALUES (?, ?, ?)";
        try (Connection con = db.getConnection(); 
             PreparedStatement pst = con.prepareStatement(sentencia);) {
            pst.setString(1, usuario);
            pst.setString(2, contrasena);
            pst.setString(3, rol);
            pst.execute();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }
    
    /**
     * Busca las credenciales de un usuario en la base de datos.
     * 
     * @param usuario, el nombre de usuario que se desea buscar.
     * @param contrasena, la contraseña asociada al usuario.
     * @return el rol del usuario si las credenciales coinciden, o null en caso contrario.
     */
    public Credenciales findCredenciales(String usuario, String contrasena) {
        String sentencia = "SELECT rol FROM Credenciales WHERE usuario = ? AND contrasena = ?";
        try (Connection con = db.getConnection(); 
             PreparedStatement pst = con.prepareStatement(sentencia);) {
            pst.setString(1, usuario);
            pst.setString(2, contrasena);
            
            ResultSet rs = pst.executeQuery();
            
            if (rs.next()) {
            	String rol =  rs.getString("rol");  
            	Credenciales c = new Credenciales(usuario, contrasena, rol);  
            	return c;
            } else {
                return null;  
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return null;  
        }
    }


    /**
     * Verifica si el nombre de usuario ya existe en la base de datos.
     * 
     * @param usuario, el nombre de usuario que se desea verificar.
     * @return true si el usuario existe, false si no.
     */
    public boolean existeUsuario(String usuario) {
        String sentencia = "SELECT * FROM Credenciales WHERE usuario = ?";
        try (Connection con = db.getConnection(); 
             PreparedStatement pst = con.prepareStatement(sentencia);) {
            pst.setString(1, usuario);
            
            ResultSet rs = pst.executeQuery();
            
            if (rs.next()) {
                return true;  
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;  
    }
}
