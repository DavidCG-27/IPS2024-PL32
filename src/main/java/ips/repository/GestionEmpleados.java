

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
	private static String SELECT_HORARIO_SEMANAL = "SELECT h.h_inicio, h.h_fin, h.id"
			+ " FROM Empleados e"
			+ " JOIN Asignacion_Empleados ae ON e.id = ae.empleado_id"
			+ " JOIN Horarios h ON ae.horario_id = h.id"
			+ " WHERE e.id = ?"
			+ "  AND ae.tipo_reserva = 'TRABAJO'"
			+ "  AND ae.tipo_horario = 'SEMANAL'";
	private static String SELECT_DNI = "SELECT nombre FROM Empleados WHERE dni = ?";
	private static String INSERT = "INSERT INTO Empleados (dni, nombre, apellido, telefono, fecha_nacimiento, posicion, salario, es_deportivo) "
			+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
	private static String SELECT = "SELECT * FROM Empleados";
	private static final String[] puestosDeportivos = { "Jugador", "Entrenador" };
	private static final String[] puestosNoDeportivos = { "Gerente", "Vendedor de entradas/abonos",
			"Encargados de tienda", "Gestor de instalaciones", "Empleados de tienda", "Jardinería", "Cocina",
			"Director de comunicaciones" };
	private static final String SELECT_HORARIO_DIARIO = "SELECT h.h_inicio, h.h_fin, h.fecha, h.id"
	        + " FROM Empleados e"
	        + " JOIN Asignacion_Empleados ae ON e.id = ae.empleado_id"
	        + " JOIN Horarios h ON ae.horario_id = h.id"
	        + " WHERE e.id = ?"
	        + "  AND ae.tipo_reserva = 'TRABAJO'"
	        + "  AND ae.tipo_horario = 'DIARIO'";

	private static final String DELETE_HORARIO = "DELETE FROM Asignacion_Empleados WHERE empleado_id = ? AND horario_id = ?";

	/**
	 * Añade empleados a la base de datos
	 * 
	 * @param empleado Empleado a añadir
	 * @return true si se añadio correctamente o false en caso contrario
	 */
	public boolean aniadirEmpleados(Empleado empleado) {
		try (Connection con = db.getConnection(); PreparedStatement pst = con.prepareStatement(INSERT);) {
			pst.setString(1, empleado.getDni());
			pst.setString(2, empleado.getNombre());
			pst.setString(3, empleado.getApellido());
			pst.setString(4, empleado.getTelefono());
			pst.setString(5, empleado.getFechaNacimiento());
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
	 * Imprime por pantalla el resultado de un SELECT contenido en el ResultSet
	 * (para pruebas)
	 * 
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
	 * 
	 * @param esDeportivo true si es deportivo y false si no
	 * @return lista de puestos disponibles
	 */
	public String[] puestosDisponibles(boolean esDeportivo) {
		if (esDeportivo) {
			return puestosDeportivos;
		} else {
			return puestosNoDeportivos;
		}
	}

	/**
	 * Devuelve los empleados en forma de lista de String
	 * 
	 * @return
	 */
	public List<String[]> getEmpleadosListaString() {
		try (Connection con = db.getConnection(); Statement st = con.createStatement();) {
			ResultSet rs = st.executeQuery(SELECT);
			List<String[]> result = new ArrayList<>();

			while (rs.next()) {
				String id = rs.getString(1);
				String dni = rs.getString(2);
				String nombre = rs.getString(3);
				String apellido = rs.getString(4);
				String telefono = rs.getString(5);
				String fecha_nacimiento = (rs.getString(6));
				String posicion = rs.getString(7);
				int salario = rs.getInt(8);
				boolean esDeportivo = rs.getBoolean(9);
				result.add(
						new Empleado(id, dni, nombre, apellido, telefono, fecha_nacimiento, posicion, salario, esDeportivo)
								.formateaEmpleado());
			}
			return result;
		} catch (SQLException e) {
			System.out.println("ERROR al acceder a la base de datos");
			e.printStackTrace();
		}
		return null;
	}

	/**
	 * Retorna los datos basicos de un empleado en un array de String
	 * 
	 * @param id DNI del empleado
	 * @return En un array, el nombre, apellido, telefono, fecha de nacimiento
	 *         y salario.
	 */
	public String[] obtenerDatosEmpleado(String id) {
		String[] result = new String[7];
		try (Connection con = db.getConnection(); Statement st = con.createStatement();) {
			String query = "SELECT nombre, apellido, telefono, fecha_nacimiento, salario FROM Empleados WHERE id = '"+id+"'";
			ResultSet rs = st.executeQuery(query);
			result[0]=rs.getString(1); 
			result[1]=rs.getString(2); 
			result[2]=rs.getString(3); 
			result[3]=rs.getString(4); 
			result[4]=rs.getInt(5)+""; 
			return result;
		} catch (SQLException e) {
			System.out.println("ERROR al acceder a la base de datos");
			e.printStackTrace();
		}
		return null;
	}

	/**
	 * Actualiza el empleado con los datos pasados como parametro
	 * @param datosEmpleado DNI, nombre, apellido, telefono, fecha, salario
	 * @param dni_empleado DNI del empleado (para buscarlo)
	 */
	public void actualizarEmpleado(String[] datosEmpleado, String dni_empleado) {
        String query = "UPDATE Empleados SET "
        		+ "dni = ?, "
                + "nombre = ?, "
                + "apellido = ?, "
                + "telefono = ?, "
                + "fecha_nacimiento = ?, "
                + "salario = ? "
                + "WHERE dni = ?";

        try (Connection con = db.getConnection();PreparedStatement pst = con.prepareStatement(query)) {
        	pst.setString(1, datosEmpleado[0]); // DNI
            pst.setString(2, datosEmpleado[1]); // Nombre
            pst.setString(3, datosEmpleado[2]); // Apellido
            pst.setString(4, datosEmpleado[3]); // Teléfono
            pst.setString(5, datosEmpleado[4]); // Fecha de nacimiento
            pst.setDouble(6, Double.parseDouble(datosEmpleado[5])); // Salario
            pst.setString(7, dni_empleado); // DNI actual (para la cláusula WHERE)
            
            pst.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (NumberFormatException e) {
            System.out.println("Error al convertir el salario a un número.");
        }
    }

	public boolean eliminarEmpleado(String dni) {
		
		// Verifica que el DNI no sea nulo o vacío
        if (dni == null || dni.trim().isEmpty()) {
            throw new IllegalArgumentException("El DNI no puede ser nulo o vacío.");
        }
        
        String query = "DELETE FROM Empleados WHERE dni = ?";

        try (Connection con = db.getConnection(); PreparedStatement pst = con.prepareStatement(query)) {
        	pst.setString(1, dni);

            int filasEliminadas = pst.executeUpdate();
            
            if (filasEliminadas > 0) {
               return true;
            } else {
                return false;
            }
        } catch (SQLException e) {
            return false;
        }
	}

	/**
	 * Comprueba que el DNI no este asociado a ningun empleado más (es clave primaria)
	 * @param dni 
	 * @return true si no existe el DNI en la base de datos o false en caso contrario
	 */
	public boolean compruebaDni(String dni) {
		try (Connection con = db.getConnection(); PreparedStatement pst = con.prepareStatement(SELECT_DNI);) {
			pst.setString(1, dni);
			ResultSet rs = pst.executeQuery();
			return !rs.next();
		} catch (SQLException e) {
            return false;
        }
	}

	public List<String> getHorarioSemanal(String id) {
		List<String> result = new ArrayList<>();
		try (Connection con = db.getConnection(); PreparedStatement pst = con.prepareStatement(SELECT_HORARIO_SEMANAL);) {
			pst.setString(1, id);
			ResultSet rs = pst.executeQuery();
			if(rs.next()) {
				result.add(rs.getString(1));
				result.add(rs.getString(2));
				result.add(rs.getString(3));
			}
			else {
				result.add("Sin horario"); 
				result.add("Sin horario");
				result.add("");
			}
			return result;
		} catch (SQLException e) {
			result.add("Sin horario");
			result.add("Sin horario");
			result.add("");
            return result;
        }
	}

	public List<List<String>> getHorarioDiario(String id) {
		List<List<String>> result = new ArrayList<>();
		try (Connection con = db.getConnection(); PreparedStatement pst = con.prepareStatement(SELECT_HORARIO_DIARIO);) {
			pst.setString(1, id);
			ResultSet rs = pst.executeQuery();
			while(rs.next()) {
				List<String> horario = new ArrayList<>();
				horario.add(rs.getString(1));
				horario.add(rs.getString(2));
				horario.add(rs.getString(3));
				horario.add(rs.getString(4));
				result.add(horario);
			}
			return result;
		} catch (SQLException e) {
			e.printStackTrace();
			return result;
        }
	}

	public boolean eliminarHorario(String id_horario, String id_empleado) {
		try (Connection con = db.getConnection();
			PreparedStatement pst = con.prepareStatement(DELETE_HORARIO);) {
	        pst.setString(1, id_horario);
	        pst.setString(2, id_empleado);
	        
	        int filasAfectadas = pst.executeUpdate();
	        
	        if (filasAfectadas > 0) {
	            return true; 
	        } else {
	            return false;
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	        return false;
	    }
	}

}
