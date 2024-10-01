package ips.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData; 
import java.sql.SQLException;
import java.sql.Statement;
import java.util.*;

import ips.model.Empleado;
import ips.util.Database;

public class GestionEmpleados {
	private static Database db = new Database();
	private static String INSERT = "INSERT INTO Empleados (dni, nombre, apellido, telefono, fecha_nacimiento, posicion, salario, es_deportivo) "
			+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
	private static String SELECT = "SELECT * FROM Empleados";
	private static final String[] puestosDeportivos = {"Jugador", "Entrenador"};
	private static final String[] puestosNoDeportivos = {"Gerente", "Vendedor de entradas/abonos", "Encargados de tienda", "Gestor de instalaciones", "Empleados de tienda", "Jardinería", "Cocina", "Director de comunicaciones"};

	/**
	 * Añade empleados a la base de datos
	 * 
	 * @param empleado Empleado a añadir
	 * @return true si se añadio correctamente o false en caso contrario
	 */
	public boolean aniadirEmpleados(Empleado empleado) {
		try(Connection con = db.getConnection();
				PreparedStatement pst = con.prepareStatement(INSERT);){
			pst.setString(1, empleado.getDni());
			pst.setString(2, empleado.getNombre());
			pst.setString(3, empleado.getApellido());
			pst.setString(4, empleado.getTelefono());
			pst.setDate(5, new java.sql.Date(empleado.getFechaNacimiento().getTime()));
			pst.setString(6, empleado.getPosicion());
			pst.setInt(7, empleado.getSalario());
			pst.setBoolean(8, empleado.isDeportivo());

			pst.execute();
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
		return true;
		 
	}
	
	/**
	 * Imprime por pantalla el resultado de un SELECT contenido en el ResultSet (para pruebas)
	 * @param resultSet
	 * @throws SQLException
	 */
	public static void printResultSet(ResultSet resultSet) throws SQLException {
        // Obtiene los metadatos del ResultSet para obtener el número de columnas
        ResultSetMetaData metaData = resultSet.getMetaData();
        int columnCount = metaData.getColumnCount();

        // Imprime los nombres de las columnas
        for (int i = 1; i <= columnCount; i++) {
            System.out.print(metaData.getColumnName(i) + "\t");
        }
        System.out.println();

        // Recorre el ResultSet e imprime cada fila
        while (resultSet.next()) {
            for (int i = 1; i <= columnCount; i++) {
                System.out.print(resultSet.getObject(i) + "\t");
            }
            System.out.println();
        }
    }
	
	/**
	 * Devuelve una lista con los puestos disponibles según si es deportivo o no
	 * @param esDeportivo true si es deportivo y false si no
	 * @return lista de puestos disponibles
	 */
	public String[] puestosDisponibles(boolean esDeportivo) {
		if(esDeportivo) {
			return puestosDeportivos;
		}
		else {
			return puestosNoDeportivos;
		}
	}

	/**
	 * Devuelve los empleados en forma de lista de String
	 * @return
	 */
<<<<<<< Upstream, based on origin/rama_david
	public List<String[]> getEmpleadosListaString() {
		try(Connection con = db.getConnection();
			Statement st = con.createStatement();)
		{
			ResultSet rs = st.executeQuery(SELECT);
			List<String[]> result = new ArrayList<>();
			
	        while (rs.next()) {
		        String dni = rs.getString(1);
		    	String nombre = rs.getString(2);
		    	String apellido = rs.getString(3);
		    	String telefono = rs.getString(4);
		    	Date fecha_nacimiento = (Date) rs.getObject(5);
		    	String posicion = rs.getString(6);
		    	int salario = rs.getInt(7);
		    	boolean esDeportivo = rs.getBoolean(8);
		    	result.add(new Empleado(dni, nombre, apellido, telefono, fecha_nacimiento, posicion, salario, esDeportivo).formateaEmpleado());
=======
	public List<String> getEmpleadosListaString() {
		try(Connection con = db.getConnection();
			Statement st = con.createStatement();)
		{
			ResultSet rs = st.executeQuery(SELECT);
			List<String> result = new ArrayList<>();
			
	        while (rs.next()) {
		        String dni = rs.getString(1);
		    	String nombre = rs.getString(2);
		    	String apellido = rs.getString(3);
		    	String telefono = rs.getString(4);
		    	Date fecha_nacimiento = (Date) rs.getObject(5);
		    	String posicion = rs.getString(6);
		    	int salario = rs.getInt(7);
		    	boolean esDeportivo = rs.getBoolean(8);
		    	result.add(new Empleado(dni, nombre, apellido, telefono, fecha_nacimiento, posicion, salario, esDeportivo).toString());
>>>>>>> 66bbb34 Nuevos avances en historia de usuario Creado metodo toString en clase Empleado
	        }
	        return result;
		}
		catch(SQLException e) {
			System.out.println("ERROR al acceder a la base de datos");
			e.printStackTrace();
		}
		return null;
	}

}
