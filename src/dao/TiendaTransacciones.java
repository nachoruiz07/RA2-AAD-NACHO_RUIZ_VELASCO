package dao;

import conexion.ConexionBD;
import modelo.Videojuego;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class TiendaTransacciones {

    public int registrarCategoriaConVideojuego(
            String nombreCategoria, Videojuego videojuego,
            boolean forzarError) throws SQLException {

        String sqlCategoria =
                "INSERT INTO categorias (nombre) VALUES (?)";

        String sqlVideojuego =
                "INSERT INTO videojuegos " +
                        "(titulo, plataforma, precio, stock, id_categoria) " +
                        "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = ConexionBD.conectar()) {

            boolean autoCommitOriginal = con.getAutoCommit();

            // Iniciamos la transaccion
            con.setAutoCommit(false);

            boolean transaccionFinalizada = false;

            try {

                // Operacion 1: insertar la categoria
                int idCategoria;

                try (PreparedStatement ps1 = con.prepareStatement(
                        sqlCategoria, Statement.RETURN_GENERATED_KEYS)) {

                    ps1.setString(1, nombreCategoria);
                    ps1.executeUpdate();

                    try (ResultSet claves = ps1.getGeneratedKeys()) {

                        if (!claves.next()) {
                            throw new SQLException(
                                    "No se ha obtenido el ID de la categoria.");
                        }

                        idCategoria = claves.getInt(1);
                    }
                }

                System.out.println("Categoria insertada con ID: "
                        + idCategoria);

                // Provocamos un fallo entre las dos operaciones
                if (forzarError) {
                    throw new SQLException(
                            "Fallo forzado para probar el rollback.");
                }

                // Operacion 2: insertar el videojuego
                int idVideojuego;

                try (PreparedStatement ps2 = con.prepareStatement(
                        sqlVideojuego, Statement.RETURN_GENERATED_KEYS)) {

                    ps2.setString(1, videojuego.getTitulo());
                    ps2.setString(2, videojuego.getPlataforma());
                    ps2.setBigDecimal(3, videojuego.getPrecio());
                    ps2.setInt(4, videojuego.getStock());
                    ps2.setInt(5, idCategoria);

                    ps2.executeUpdate();

                    try (ResultSet claves = ps2.getGeneratedKeys()) {

                        if (!claves.next()) {
                            throw new SQLException(
                                    "No se ha obtenido el ID del videojuego.");
                        }

                        idVideojuego = claves.getInt(1);
                    }
                }

                System.out.println("Videojuego insertado con ID: "
                        + idVideojuego);

                // Confirmamos las dos operaciones
                con.commit();
                transaccionFinalizada = true;

                System.out.println("[COMMIT] Cambios guardados correctamente.");

                return idVideojuego;

            } catch (SQLException | RuntimeException e) {

                // Deshacemos los cambios si ocurre un error
                try {
                    con.rollback();
                    transaccionFinalizada = true;

                    System.out.println("[ROLLBACK] Cambios deshechos.");

                } catch (SQLException exRollback) {
                    e.addSuppressed(exRollback);
                }

                throw e;

            } finally {

                // Restauramos el autocommit
                if (transaccionFinalizada) {
                    con.setAutoCommit(autoCommitOriginal);
                }
            }
        }
    }
}