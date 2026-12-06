package conexion;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public final class ConexionBD {

    private static final Path FICHERO_CONFIG = Path.of("config.properties");

    private static Properties configuracion;

    private ConexionBD() {
        // Evitamos crear objetos de esta clase
    }

    public static Connection conectar() throws SQLException {

        Properties cfg = cargarConfiguracion();

        String url = cfg.getProperty("db.url");
        String usuario = cfg.getProperty("db.user");
        String password = System.getenv("AD_DB_PASSWORD");

        if (password == null) {
            password = cfg.getProperty("db.password");
        }

        try {
            return DriverManager.getConnection(url, usuario, password);

        } catch (SQLException e) {

            System.err.println("No se pudo establecer la conexión con la base de datos.");
            System.err.println("Código de error: " + e.getErrorCode()
                    + " | SQLState: " + e.getSQLState());

            throw new SQLException(
                    "No se pudo abrir la conexión con la base de datos.",
                    e.getSQLState(),
                    e.getErrorCode(),
                    e
            );
        }
    }

    private static synchronized Properties cargarConfiguracion() throws SQLException {

        if (configuracion == null) {

            Properties p = new Properties();

            try (InputStream in = Files.newInputStream(FICHERO_CONFIG)) {
                p.load(in);

            } catch (IOException e) {
                throw new SQLException("No se pudo leer config.properties", e);
            }

            configuracion = p;
        }

        return configuracion;
    }
}