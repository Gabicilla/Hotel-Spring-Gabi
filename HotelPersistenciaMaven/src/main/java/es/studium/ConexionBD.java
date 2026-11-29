package es.studium;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/** Gestiona la conexión JDBC con la base de datos MySQL local. */
public final class ConexionBD {

    private static final Properties CONFIGURACION = new Properties();

    static {
        // Se leen los datos de conexión desde src/main/resources/db.properties.
        try (InputStream entrada = ConexionBD.class.getResourceAsStream("/db.properties")) {
            if (entrada == null) {
                throw new IllegalStateException("No se encuentra el archivo db.properties.");
            }
            CONFIGURACION.load(entrada);
            Class.forName(CONFIGURACION.getProperty("db.driver"));
        } catch (IOException | ClassNotFoundException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private ConexionBD() {
        // Evita crear objetos de una clase que solo ofrece métodos estáticos.
    }

    /** Abre y devuelve una conexión nueva con MySQL. */
    public static Connection obtenerConexion() throws SQLException {
        String url = CONFIGURACION.getProperty("db.url");
        String usuario = CONFIGURACION.getProperty("db.user");
        String clave = CONFIGURACION.getProperty("db.password");
        return DriverManager.getConnection(url, usuario, clave);
    }
}
