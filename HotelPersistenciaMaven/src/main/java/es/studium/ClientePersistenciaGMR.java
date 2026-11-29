package es.studium;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Set;

/** Ejecuta las operaciones CRUD de la tabla clienteGMR */
public final class ClientePersistenciaGMR {

    private static final String TABLA = "clienteGMR";

    // Los nombres de columna no se pueden enviar como parámetros JDBC
    // Por eso se valida campo contra esta lista antes de construir la consulta
    private static final Set<String> CAMPOS_VALIDOS = Set.of(
            "idCliente", "nombre", "apellidos", "email", "dni", "clave"
    );

    // La clave primaria no se modifica desde actualizarCliente
    private static final Set<String> CAMPOS_ACTUALIZABLES = Set.of(
            "nombre", "apellidos", "email", "dni", "clave"
    );

    private ClientePersistenciaGMR() {
    }

    /** Inserta un cliente y devuelve el identificador generado; -1 si falla */
    public static int crearCliente(String nombre, String apellidos, String email,
                                   String dni, String clave) {
        String sql = "INSERT INTO " + TABLA
                + " (nombre, apellidos, email, dni, clave) VALUES (?, ?, ?, ?, ?)";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            sentencia.setString(1, nombre);
            sentencia.setString(2, apellidos);
            sentencia.setString(3, email);
            sentencia.setString(4, dni);
            sentencia.setString(5, clave);

            int filas = sentencia.executeUpdate();
            if (filas == 0) {
                return -1;
            }

            try (ResultSet clavesGeneradas = sentencia.getGeneratedKeys()) {
                if (clavesGeneradas.next()) {
                    return clavesGeneradas.getInt(1);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al crear el cliente: " + e.getMessage());
        }
        return -1;
    }

    /** Devuelve como texto el valor de una columna del cliente; null si no existe */
    public static String leerCliente(int idCliente, String campo) {
        if (campo == null || !CAMPOS_VALIDOS.contains(campo)) {
            System.err.println("Campo no válido: " + campo);
            return null;
        }

        String sql = "SELECT " + campo + " FROM " + TABLA + " WHERE idCliente = ?";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, idCliente);
            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    return resultado.getString(1);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al leer el cliente: " + e.getMessage());
        }
        return null;
    }

    /** Actualiza una columna del cliente. Devuelve true si se modificó una fila */
    public static boolean actualizarCliente(int idCliente, String campo, String nuevoValor) {
        if (campo == null || !CAMPOS_ACTUALIZABLES.contains(campo)) {
            System.err.println("Campo no válido o no modificable: " + campo);
            return false;
        }

        String sql = "UPDATE " + TABLA + " SET " + campo + " = ? WHERE idCliente = ?";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, nuevoValor);
            sentencia.setInt(2, idCliente);
            return sentencia.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar el cliente: " + e.getMessage());
            return false;
        }
    }

    /** Elimina el cliente indicado. Devuelve true si se eliminó una fila */
    public static boolean eliminarCliente(int idCliente) {
        String sql = "DELETE FROM " + TABLA + " WHERE idCliente = ?";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, idCliente);
            return sentencia.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar el cliente: " + e.getMessage());
            return false;
        }
    }
}
