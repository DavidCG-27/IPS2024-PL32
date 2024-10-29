package ips.repository;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import ips.model.Noticia;
import ips.util.Database;

public class GestionNoticias {

	private static Database db = new Database();
	private static final String SELECT_ALL = "SELECT * FROM Noticias";
	
	public List<Noticia> getNoticias(){
		try (Connection con = db.getConnection();){
			Statement st = con.createStatement();
			ResultSet rs = st.executeQuery(SELECT_ALL);
			return toListNoticias(rs);
		}catch(SQLException e) {
			return new ArrayList<Noticia>();
		}
	}

	private List<Noticia> toListNoticias(ResultSet rs) throws SQLException {
		List<Noticia> result = new ArrayList<Noticia>();
		if(!rs.next()) {
			return result;
		}
		do {
			if(rs.getString("imagen")!=null) {
				result.add(new Noticia(rs.getInt("id"), rs.getString("titulo"), rs.getString("contenido"),rs.getString("imagen")));
			}
			else {
				result.add(new Noticia(rs.getInt("id"), rs.getString("titulo"), rs.getString("contenido")));
			}
		}while(rs.next());
		
		return result;
	}
	
}
