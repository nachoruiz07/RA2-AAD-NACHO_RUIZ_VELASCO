package dao;

import conexion.ConexionBD;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;

public class ProcedimientosDAO {

    public int contarPorPlataforma(String plataforma)
            throws SQLException {

        String llamada = "{call sp_contar_por_plataforma(?, ?)}";

        try (Connection con = ConexionBD.conectar();
             CallableStatement cs = con.prepareCall(llamada)) {

            cs.setString(1, plataforma);

            cs.registerOutParameter(2, Types.INTEGER);

            cs.execute();

            return cs.getInt(2);
        }
    }
}