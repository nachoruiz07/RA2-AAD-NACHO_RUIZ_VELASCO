package app;

import conexion.ConexionBD;
import conexion.EjecutorScript;
import dao.VideojuegoDAO;
import dao.CategoriaDAO;
import dao.TiendaTransacciones;
import dao.ProcedimientosDAO;
import modelo.Videojuego;
import modelo.Categoria;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.SQLException;
import java.util.Scanner;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class Main {

    private static final VideojuegoDAO videojuegoDAO = new VideojuegoDAO();
    private static final CategoriaDAO categoriaDAO = new CategoriaDAO();
    private static final TiendaTransacciones transacciones =
            new TiendaTransacciones();
    private static final ProcedimientosDAO procedimientosDAO =
            new ProcedimientosDAO();

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {

            mostrarMenu();
            String opcion = teclado.nextLine().trim();

            try {

                switch (opcion) {
                    case "1" -> probarConexion();
                    case "2" -> crearEsquemaYDatos();
                    case "3" -> insertarVideojuego(teclado);
                    case "4" -> actualizarPrecio(teclado);
                    case "5" -> eliminarVideojuego(teclado);
                    case "6" -> realizarConsultas(teclado);
                    case "7" -> DemoRecursos.demostrar();
                    case "8" -> probarTransaccion(teclado);
                    case "9" -> probarProcedimiento(teclado);
                    case "0" -> salir = true;
                    default -> System.out.println("Opción no válida.");
                }

            } catch (SQLException e) {
                System.err.println("[ERROR SQL] Operación no realizada.");
                System.err.println("Código de error: " + e.getErrorCode());

            } catch (IOException e) {
                System.err.println("[ERROR] No se pudo leer el fichero SQL.");

            } catch (NumberFormatException e) {
                System.err.println("[ERROR] Debes introducir un número válido.");
            }
        }

        teclado.close();
        System.out.println("Fin.");
    }

    private static void mostrarMenu() {

        System.out.println();
        System.out.println("===== TIENDA DE VIDEOJUEGOS =====");
        System.out.println("1. Probar la conexión");
        System.out.println("2. Crear esquema y datos iniciales");
        System.out.println("3. Insertar videojuego");
        System.out.println("4. Actualizar precio");
        System.out.println("5. Eliminar videojuego");
        System.out.println("6. Realizar consultas");
        System.out.println("7. Comprobar cierre de recursos");
        System.out.println("8. Probar transacciones");
        System.out.println("9. Probar procedimiento almacenado");
        System.out.println("0. Salir");
        System.out.print("Elige: ");
    }

    // AD-2.d - Comprobar la conexion
    private static void probarConexion() throws SQLException {

        try (Connection con = ConexionBD.conectar()) {

            System.out.println("[OK] Conexión abierta satisfactoriamente");

            DatabaseMetaData meta = con.getMetaData();

            System.out.println("Gestor: " + meta.getDatabaseProductName()
                    + " " + meta.getDatabaseProductVersion());

            System.out.println("Driver: " + meta.getDriverName()
                    + " " + meta.getDriverVersion());
        }
    }

    // AD-2.e - Crear la estructura y los datos iniciales
    private static void crearEsquemaYDatos()
            throws SQLException, IOException {

        Path esquema = Path.of("sql", "esquema_mariadb.sql");
        Path datos = Path.of("sql", "datos_iniciales.sql");

        try (Connection con = ConexionBD.conectar()) {

            int n1 = EjecutorScript.ejecutar(con, esquema);

            System.out.println("[OK] " + esquema + ": "
                    + n1 + " sentencias ejecutadas.");

            int n2 = EjecutorScript.ejecutar(con, datos);

            System.out.println("[OK] " + datos + ": "
                    + n2 + " sentencias ejecutadas.");
        }
    }

    // AD-2.f y AD-2.g - Insertar un videojuego
    private static void insertarVideojuego(Scanner teclado)
            throws SQLException {

        System.out.print("Título: ");
        String titulo = teclado.nextLine();

        System.out.print("Plataforma: ");
        String plataforma = teclado.nextLine();

        System.out.print("Precio (usar punto): ");
        BigDecimal precio = new BigDecimal(teclado.nextLine());

        System.out.print("Stock: ");
        int stock = Integer.parseInt(teclado.nextLine());

        System.out.print("ID de la categoría: ");
        int idCategoria = Integer.parseInt(teclado.nextLine());

        Videojuego v = new Videojuego(
                0, titulo, plataforma, precio, stock, idCategoria);

        int id = videojuegoDAO.insertar(v);

        if (id > 0) {
            System.out.println("[OK] Videojuego insertado con ID: " + id);
            System.out.println(v);
        } else {
            System.out.println("No se pudo insertar el videojuego.");
        }
    }

    // AD-2.f - Actualizar el precio
    private static void actualizarPrecio(Scanner teclado)
            throws SQLException {

        System.out.print("ID del videojuego: ");
        int id = Integer.parseInt(teclado.nextLine());

        System.out.print("Nuevo precio (usar punto): ");
        BigDecimal nuevoPrecio = new BigDecimal(teclado.nextLine());

        if (videojuegoDAO.actualizarPrecio(id, nuevoPrecio)) {
            System.out.println("[OK] Precio actualizado.");
        } else {
            System.out.println("No se ha actualizado ningún videojuego.");
        }
    }

    // AD-2.f - Eliminar un videojuego
    private static void eliminarVideojuego(Scanner teclado)
            throws SQLException {

        System.out.print("ID del videojuego: ");
        int id = Integer.parseInt(teclado.nextLine());

        if (videojuegoDAO.eliminar(id)) {
            System.out.println("[OK] Videojuego eliminado.");
        } else {
            System.out.println("No se ha encontrado el videojuego.");
        }
    }

    // AD-2.h - Realizar consultas
    private static void realizarConsultas(Scanner teclado)
            throws SQLException {

        System.out.print("Plataforma que quieres consultar: ");
        String plataforma = teclado.nextLine();

        System.out.print("ID del videojuego que quieres buscar: ");
        int id = Integer.parseInt(teclado.nextLine());

        // Consulta general
        System.out.println("\n--- TODOS LOS VIDEOJUEGOS ---");

        for (Videojuego v : videojuegoDAO.listarTodos()) {
            System.out.println(v);
        }

        // Consulta filtrada
        System.out.println("\n--- VIDEOJUEGOS DE " + plataforma + " ---");

        List<Videojuego> filtrados =
                videojuegoDAO.listarPorPlataforma(plataforma);

        if (filtrados.isEmpty()) {
            System.out.println("No se han encontrado videojuegos.");
        } else {
            for (Videojuego v : filtrados) {
                System.out.println(v);
            }
        }

        // Buscar por identificador
        System.out.println("\n--- BUSCAR VIDEOJUEGO CON ID " + id + " ---");

        Optional<Videojuego> resultado = videojuegoDAO.buscarPorId(id);

        if (resultado.isPresent()) {
            System.out.println(resultado.get());
        } else {
            System.out.println("No se ha encontrado el videojuego.");
        }

        // Consulta agregada
        System.out.println("\n--- VIDEOJUEGOS POR PLATAFORMA ---");

        Map<String, Integer> cantidades =
                videojuegoDAO.contarPorPlataforma();

        for (Map.Entry<String, Integer> dato : cantidades.entrySet()) {
            System.out.println(dato.getKey() + ": " + dato.getValue());
        }

        // Consulta con JOIN
        System.out.println("\n--- VIDEOJUEGOS Y CATEGORIAS ---");

        for (String linea : videojuegoDAO.listarConCategoria()) {
            System.out.println(linea);
        }

        // Listado de categorias
        System.out.println("\n--- TODAS LAS CATEGORIAS ---");

        for (Categoria c : categoriaDAO.listarTodos()) {
            System.out.println(c);
        }
    }

    // AD-2.j - Probar una transaccion
    private static void probarTransaccion(Scanner teclado)
            throws SQLException {

        System.out.print("Nombre de la nueva categoría: ");
        String nombreCategoria = teclado.nextLine();

        System.out.print("Título del videojuego: ");
        String titulo = teclado.nextLine();

        System.out.print("Plataforma: ");
        String plataforma = teclado.nextLine();

        System.out.print("Precio (usar punto): ");
        BigDecimal precio = new BigDecimal(teclado.nextLine());

        System.out.print("Stock: ");
        int stock = Integer.parseInt(teclado.nextLine());

        System.out.print("¿Forzar error? (s/n): ");
        boolean forzarError = teclado.nextLine().equalsIgnoreCase("s");

        Videojuego v = new Videojuego(
                0, titulo, plataforma, precio, stock, 0);

        System.out.println("\n--- ANTES DE LA TRANSACCION ---");
        comprobarDatosTransaccion(nombreCategoria, titulo);

        System.out.println("\n--- EJECUTANDO TRANSACCION ---");

        try {

            int id = transacciones.registrarCategoriaConVideojuego(
                    nombreCategoria, v, forzarError);

            System.out.println("[OK] Videojuego registrado con ID: " + id);

        } catch (SQLException e) {
            System.out.println("[ERROR] No se ha completado la transacción.");
        }

        System.out.println("\n--- DESPUES DE LA TRANSACCION ---");
        comprobarDatosTransaccion(nombreCategoria, titulo);
    }

    // Comprobar los datos antes y despues de la transaccion
    private static void comprobarDatosTransaccion(
            String nombreCategoria, String titulo) throws SQLException {

        boolean categoriaEncontrada = false;
        boolean videojuegoEncontrado = false;

        for (Categoria c : categoriaDAO.listarTodos()) {

            if (c.getNombre().equalsIgnoreCase(nombreCategoria)) {
                System.out.println(c);
                categoriaEncontrada = true;
            }
        }

        if (!categoriaEncontrada) {
            System.out.println("La categoría " + nombreCategoria
                    + " no existe.");
        }

        for (Videojuego v : videojuegoDAO.listarTodos()) {

            if (v.getTitulo().equalsIgnoreCase(titulo)) {
                System.out.println(v);
                videojuegoEncontrado = true;
            }
        }

        if (!videojuegoEncontrado) {
            System.out.println("El videojuego " + titulo
                    + " no existe.");
        }
    }

    // Actividad opcional - Procedimiento almacenado
    private static void probarProcedimiento(Scanner teclado)
            throws SQLException {

        System.out.print("Plataforma que quieres consultar: ");
        String plataforma = teclado.nextLine();

        int total = procedimientosDAO.contarPorPlataforma(plataforma);

        System.out.println("[OK] Procedimiento ejecutado correctamente.");
        System.out.println("Plataforma: " + plataforma);
        System.out.println("Total de videojuegos: " + total);
    }
}