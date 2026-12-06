package dao;

import conexion.ConexionBD;
import modelo.Videojuego;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.LinkedHashMap;
import java.util.Optional;

public class VideojuegoDAO {

    // Insertar un videojuego
    // Insertar un videojuego
    public int insertar(Videojuego v) throws SQLException {

        String sql = "INSERT INTO videojuegos " +
                "(titulo, plataforma, precio, stock, id_categoria) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, v.getTitulo());
            ps.setString(2, v.getPlataforma());
            ps.setBigDecimal(3, v.getPrecio());
            ps.setInt(4, v.getStock());
            ps.setInt(5, v.getIdCategoria());

            int filas = ps.executeUpdate();

            if (filas > 0) {

                try (ResultSet claves = ps.getGeneratedKeys()) {

                    if (claves.next()) {
                        v.setId(claves.getInt(1));
                        return v.getId();
                    }
                }
            }

            return 0;
        }
    }

    // Actualizar el precio de un videojuego
    public boolean actualizarPrecio(int id, BigDecimal nuevoPrecio)
            throws SQLException {

        String sql = "UPDATE videojuegos SET precio = ? WHERE id = ?";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setBigDecimal(1, nuevoPrecio);
            ps.setInt(2, id);

            return ps.executeUpdate() > 0;
        }
    }

    // Eliminar un videojuego por su identificador
    public boolean eliminar(int id) throws SQLException {

        String sql = "DELETE FROM videojuegos WHERE id = ?";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }

    // Convertir una fila de la base de datos en un objeto Videojuego
    static Videojuego mapear(ResultSet rs) throws SQLException {

        Videojuego v = new Videojuego();

        v.setId(rs.getInt("id"));
        v.setTitulo(rs.getString("titulo"));
        v.setPlataforma(rs.getString("plataforma"));
        v.setPrecio(rs.getBigDecimal("precio"));
        v.setStock(rs.getInt("stock"));
        v.setIdCategoria(rs.getInt("id_categoria"));

        return v;
    }

    // Consulta general
    public List<Videojuego> listarTodos() throws SQLException {

        List<Videojuego> lista = new ArrayList<>();

        String sql = "SELECT id, titulo, plataforma, precio, stock, id_categoria " +
                "FROM videojuegos ORDER BY id";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapear(rs));
            }
        }

        return lista;
    }

    // Consulta filtrada por plataforma
    public List<Videojuego> listarPorPlataforma(String plataforma)
            throws SQLException {

        List<Videojuego> lista = new ArrayList<>();

        String sql = "SELECT id, titulo, plataforma, precio, stock, id_categoria " +
                "FROM videojuegos WHERE plataforma = ? ORDER BY titulo";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, plataforma);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    lista.add(mapear(rs));
                }
            }
        }

        return lista;
    }

    // Buscar por clave primaria
    public Optional<Videojuego> buscarPorId(int id) throws SQLException {

        String sql = "SELECT id, titulo, plataforma, precio, stock, id_categoria " +
                "FROM videojuegos WHERE id = ?";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return Optional.of(mapear(rs));
                }

                return Optional.empty();
            }
        }
    }

    // Consulta agregada
    public Map<String, Integer> contarPorPlataforma() throws SQLException {

        Map<String, Integer> resultado = new LinkedHashMap<>();

        String sql = "SELECT plataforma, COUNT(*) AS total " +
                "FROM videojuegos GROUP BY plataforma ORDER BY plataforma";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                resultado.put(rs.getString("plataforma"),
                        rs.getInt("total"));
            }
        }

        return resultado;
    }

    // Consulta con JOIN entre las dos tablas
    public List<String> listarConCategoria() throws SQLException {

        List<String> lista = new ArrayList<>();

        String sql = "SELECT v.titulo, v.plataforma, c.nombre AS categoria " +
                "FROM videojuegos v JOIN categorias c " +
                "ON v.id_categoria = c.id " +
                "ORDER BY c.nombre, v.titulo";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                lista.add(rs.getString("titulo")
                        + " (" + rs.getString("plataforma") + ")"
                        + " -> Categoría: " + rs.getString("categoria"));
            }
        }

        return lista;
    }
}