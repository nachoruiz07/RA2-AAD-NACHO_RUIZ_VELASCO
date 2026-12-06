package dao;

import conexion.ConexionBD;
import modelo.Categoria;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CategoriaDAO {

    // Listar todas las categorias
    public List<Categoria> listarTodos() throws SQLException {

        List<Categoria> lista = new ArrayList<>();

        String sql = "SELECT id, nombre, descripcion, activa " +
                "FROM categorias ORDER BY id";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapear(rs));
            }
        }

        return lista;
    }

    // Convertir una fila en un objeto Categoria
    static Categoria mapear(ResultSet rs) throws SQLException {

        Categoria c = new Categoria();

        c.setId(rs.getInt("id"));
        c.setNombre(rs.getString("nombre"));
        c.setDescripcion(rs.getString("descripcion"));
        c.setActiva(rs.getBoolean("activa"));

        return c;
    }
}