package conexion;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public final class EjecutorScript {

    private EjecutorScript() {
    }

    public static int ejecutar(Connection con, Path script)
            throws IOException, SQLException {

        StringBuilder sql = new StringBuilder();

        for (String linea : Files.readAllLines(script)) {
            if (!linea.trim().startsWith("--")) {
                sql.append(linea).append('\n');
            }
        }

        int ejecutadas = 0;

        try (Statement st = con.createStatement()) {

            for (String sentencia : sql.toString().split(";")) {

                String limpia = sentencia.trim();

                if (!limpia.isEmpty()) {
                    st.execute(limpia);
                    ejecutadas++;
                }
            }
        }

        return ejecutadas;
    }
}