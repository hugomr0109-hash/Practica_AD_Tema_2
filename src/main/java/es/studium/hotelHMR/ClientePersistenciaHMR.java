package es.studium.hotelHMR;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Set;

public class ClientePersistenciaHMR {

	private static final String URL = "jdbc:mysql://localhost/hotelHMR";
	private static final String USUARIO = "root";
	private static final String CLAVE = "Hugo_2007";

	private static final Set<String> CAMPOS_PERMITIDOS = Set.of(
			"idCliente", "nombre", "apellidos", "email", "dni", "clave"
	);

	private static Connection getConexion() throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		return DriverManager.getConnection(URL, USUARIO, CLAVE);
	}

	public static int crearCliente(String nombre, String apellidos, String email, String dni, String clave) {
		String sql = "INSERT INTO clienteHMR (nombre, apellidos, email, dni, clave) VALUES (?, ?, ?, ?, ?)";
		int idGenerado = -1;

		try (Connection conn = getConexion();
			 PreparedStatement pst = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

			pst.setString(1, nombre);
			pst.setString(2, apellidos);
			pst.setString(3, email);
			pst.setString(4, dni);
			pst.setString(5, clave);

			int filas = pst.executeUpdate();
			if (filas > 0) {
				try (ResultSet rs = pst.getGeneratedKeys()) {
					if (rs.next()) {
						idGenerado = rs.getInt(1);
					}
				}
			}
		} catch (ClassNotFoundException e) {
			System.err.println("Error: no se encontró el driver JDBC de MySQL. " + e.getMessage());
		} catch (SQLException e) {
			System.err.println("Error SQL al crear cliente: " + e.getMessage());
		}

		return idGenerado;
	}
	
	public static String leerCliente(int idCliente, String campo) {
		if (campo == null || !CAMPOS_PERMITIDOS.contains(campo)) {
			System.err.println("Campo no válido: " + campo);
			return null;
		}

		String sql = "SELECT " + campo + " FROM clienteHMR WHERE idCliente = ?";
		String valor = null;

		try (Connection conn = getConexion();
			 PreparedStatement pst = conn.prepareStatement(sql)) {

			pst.setInt(1, idCliente);

			try (ResultSet rs = pst.executeQuery()) {
				if (rs.next()) {
					valor = rs.getString(1);
				}
			}
		} catch (ClassNotFoundException e) {
			System.err.println("Error: no se encontró el driver JDBC de MySQL. " + e.getMessage());
		} catch (SQLException e) {
			System.err.println("Error SQL al leer cliente: " + e.getMessage());
		}

		return valor;
	}
	
	public static boolean actualizarCliente(int idCliente, String campo, String nuevoValor) {
		if (campo == null || !CAMPOS_PERMITIDOS.contains(campo) || "idCliente".equals(campo)) {
			System.err.println("Campo no actualizable o no válido: " + campo);
			return false;
		}

		String sql = "UPDATE clienteHMR SET " + campo + " = ? WHERE idCliente = ?";
		boolean actualizado = false;

		try (Connection conn = getConexion();
			 PreparedStatement pst = conn.prepareStatement(sql)) {

			pst.setString(1, nuevoValor);
			pst.setInt(2, idCliente);

			int filas = pst.executeUpdate();
			actualizado = filas > 0;
		} catch (ClassNotFoundException e) {
			System.err.println("Error: no se encontró el driver JDBC de MySQL. " + e.getMessage());
		} catch (SQLException e) {
			System.err.println("Error SQL al actualizar cliente: " + e.getMessage());
		}

		return actualizado;
	}

	public static boolean eliminarCliente(int idCliente) {
		String sql = "DELETE FROM clienteHMR WHERE idCliente = ?";
		boolean eliminado = false;

		try (Connection conn = getConexion();
			 PreparedStatement pst = conn.prepareStatement(sql)) {

			pst.setInt(1, idCliente);

			int filas = pst.executeUpdate();
			eliminado = filas > 0;
		} catch (ClassNotFoundException e) {
			System.err.println("Error: no se encontró el driver JDBC de MySQL. " + e.getMessage());
		} catch (SQLException e) {
			System.err.println("Error SQL al eliminar cliente: " + e.getMessage());
		}

		return eliminado;
	}
}