package app;

import conexion.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public final class DemoRecursos {

    private DemoRecursos() {
    }

    public static void demostrar() throws SQLException {

        Connection conRef = null;
        PreparedStatement psRef = null;
        ResultSet rsRef = null;

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(
                     "SELECT id, titulo FROM videojuegos");
             ResultSet rs = ps.executeQuery()) {

            conRef = con;
            psRef = ps;
            rsRef = rs;

            System.out.println("DENTRO del try:");
            System.out.println("Connection cerrada? "
                    + con.isClosed());
            System.out.println("PreparedStatement cerrado? "
                    + ps.isClosed());
            System.out.println("ResultSet cerrado? "
                    + rs.isClosed());
        }

        System.out.println("\nFUERA del try:");

        System.out.println("Connection cerrada? "
                + conRef.isClosed());
        System.out.println("PreparedStatement cerrado? "
                + psRef.isClosed());
        System.out.println("ResultSet cerrado? "
                + rsRef.isClosed());
    }
}