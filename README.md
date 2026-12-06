# RA2 - Acceso a Datos

**Alumno:** Nacho Ruiz Velasco  
**Curso:** 2º DAM  
**Temática:** Gestión de una tienda de videojuegos

## Descripción del proyecto

Mi proyecto consiste en una aplicación Java para gestionar una tienda de videojuegos. La aplicación permitirá añadir, consultar, modificar y eliminar videojuegos de una base de datos. Los videojuegos estarán organizados por categorías y tendrán información como el título, la plataforma, el precio y el stock disponible.

## AD-2.a - Valorar los conectores

### 1. ¿Qué es un conector o driver?

Un conector o driver es una librería que permite que un programa Java se comunique con una base de datos.

Su función es actuar como intermediario entre JDBC y el gestor de la base de datos, traduciendo las instrucciones que envía nuestro programa para que el gestor pueda entenderlas.

Normalmente, estos conectores vienen en archivos `.jar` que debemos añadir a nuestro proyecto.

### 2. Comparación entre SQLite y MariaDB

| Característica | SQLite (sqlite-jdbc) | MariaDB (mariadb-java-client) |
|---|---|---|
| Arquitectura de red | No necesita un servidor, trabaja con un fichero local. | Funciona mediante una arquitectura cliente-servidor. |
| Instalación y configuración | Basta con añadir el conector, ya que incluye el motor de SQLite. | Necesita un servidor instalado y configurado, además del conector. |
| Ventaja principal | Es fácil de instalar y utilizar. | Permite que varios usuarios trabajen con la misma base de datos. |
| Desventaja principal | Tiene limitaciones cuando varios usuarios escriben datos a la vez. | Necesita que el servidor esté en funcionamiento. |
| Tipo de driver | Autocontenido, ya que incluye el propio motor SQLite y no encaja del todo en los cuatro tipos de drivers. | Tipo 4, desarrollado en Java y conectado directamente con el gestor. |
| Procedimientos almacenados | No permite utilizarlos. | Sí permite utilizarlos. |

### 3. Ventajas e inconvenientes de utilizar conectores en mi proyecto

#### Ventajas

- Puedo utilizar JDBC para añadir videojuegos, modificar sus precios o consultar el stock sin tener que aprender una API diferente para cada gestor.
- Si en un futuro quiero cambiar de SQLite a MariaDB, puedo reutilizar gran parte del código de mi tienda de videojuegos.
- No necesito conocer cómo se comunica internamente el programa con la base de datos, ya que el conector se encarga de ello.

#### Inconvenientes

- Si el conector no está correctamente añadido al proyecto o no es compatible, la aplicación no podrá acceder al catálogo de videojuegos.
- Si cambio de gestor, tendré que modificar algunas sentencias SQL, como las que crean los identificadores de los videojuegos y las categorías.
- Tendré que convertir manualmente los datos obtenidos de las consultas en objetos Java para poder trabajar con los videojuegos dentro de mi aplicación.

## AD-2.b - Probar los dos gestores

He utilizado DB Browser for SQLite para trabajar con SQLite y phpMyAdmin para trabajar con MariaDB. En ambos gestores he creado una base de datos con una tabla de categorías de videojuegos y he insertado dos registros.

### Diferencias entre los dos gestores

SQLite me ha resultado más sencillo de configurar, ya que solo necesita un fichero y no requiere usuario ni contraseña.
En MariaDB he necesitado tener un servidor funcionando y conectarme con un usuario.
También he observado diferencias al crear las tablas, aunque las instrucciones para insertar y consultar los datos han sido las mismas.

### Evidencias

**SQLite**

![SQLite](evidencias/AD-2.b_sqlite.png)

**MariaDB**

![MariaDB](evidencias/AD-2.b_mariadb.png)

## AD-2.c - Elegir e integrar el driver

He elegido MariaDB porque en una tienda de videojuegos pueden trabajar varios empleados al mismo tiempo, consultando o modificando los precios y el stock de los videojuegos. Además, permite utilizar usuarios con diferentes permisos.

He descargado el conector mariadb-java-client, versión 3.5.10, desde Maven Central y lo he vinculado a mi proyecto de IntelliJ.

### Evidencia

![Conector JDBC vinculado](evidencias/AD-2.c_ide_jar.png)

## AD-2.d - Establecer la conexión segura

He creado la clase ConexionBD para establecer la conexión entre mi aplicación Java y MariaDB utilizando JDBC.

Los datos de conexión se encuentran en el archivo config.properties, en lugar de estar escritos directamente en el código Java. He añadido este archivo al .gitignore para evitar que las credenciales se suban al repositorio.

También he creado un archivo config.properties.example como plantilla de configuración.

Desde la clase Main he comprobado que la conexión funciona correctamente, mostrando el nombre y la versión del gestor y del driver.

Por último, he probado una contraseña incorrecta para comprobar que el programa controla el error sin mostrar los datos de conexión.

### Evidencias

**Conexión correcta**

![Conexión correcta](evidencias/AD-2.d_conexion.png)

**Fallo controlado**

![Fallo controlado](evidencias/AD-2.d_error.png)

## AD-2.e - Definir la estructura de la base de datos

Para mi proyecto he creado dos tablas: categorias y videojuegos.

La tabla categorias almacena los diferentes tipos de videojuegos, mientras que la tabla videojuegos contiene el título, la plataforma, el precio, el stock y la categoría de cada videojuego.

Las dos tablas tienen una relación 1:N, ya que una categoría puede tener varios videojuegos, pero cada videojuego pertenece a una única categoría.

He utilizado claves primarias autoincrementales para identificar los registros y una clave foránea para relacionar las tablas. También he añadido restricciones para evitar precios y cantidades de stock negativos.

He creado los archivos esquema_mariadb.sql y datos_iniciales.sql y los he ejecutado desde Java utilizando la clase EjecutorScript.

Por último, he intentado insertar un videojuego con una categoría inexistente y la base de datos ha rechazado la operación, comprobando que la clave foránea funciona correctamente.

### Evidencias

**Estructura de la base de datos**

![Estructura](evidencias/AD-2.e_estructura.png)

**Comprobación de la integridad referencial**

![Integridad referencial](evidencias/AD-2.e_integridad.png)

## AD-2.f - Modificar información

He creado la clase VideojuegoDAO para realizar las operaciones de inserción, modificación y eliminación de videojuegos.

He utilizado el patrón DAO para separar las sentencias SQL del resto de la aplicación. También he utilizado PreparedStatement para introducir los datos mediante parámetros, evitando concatenarlos directamente en las sentencias SQL.

### Insertar un videojuego

Para insertar un videojuego utilizo una sentencia INSERT y recupero el identificador generado automáticamente por la base de datos.

```java
String sql = "INSERT INTO videojuegos " +
        "(titulo, plataforma, precio, stock, id_categoria) " +
        "VALUES (?, ?, ?, ?, ?)";

ps.setString(1, titulo);
ps.setString(2, plataforma);
ps.setBigDecimal(3, precio);
ps.setInt(4, stock);
ps.setInt(5, idCategoria);

int filas = ps.executeUpdate();
```

**Antes de insertar**

![Antes de insertar](evidencias/AD-2.f_insert_antes.png)

**Después de insertar**

![Después de insertar](evidencias/AD-2.f_insert_despues.png)

### Actualizar el precio

He creado un método que permite modificar el precio de un videojuego utilizando su identificador.

```java
String sql = "UPDATE videojuegos SET precio = ? WHERE id = ?";

ps.setBigDecimal(1, nuevoPrecio);
ps.setInt(2, id);

return ps.executeUpdate() > 0;
```

**Antes de actualizar**

![Antes de actualizar](evidencias/AD-2.f_update_antes.png)

**Después de actualizar**

![Después de actualizar](evidencias/AD-2.f_update_despues.png)

### Eliminar un videojuego

He creado un método que permite eliminar un videojuego mediante su clave primaria.

```java
String sql = "DELETE FROM videojuegos WHERE id = ?";

ps.setInt(1, id);

return ps.executeUpdate() > 0;
```

**Antes de eliminar**

![Antes de eliminar](evidencias/AD-2.f_delete_antes.png)

**Después de eliminar**

![Después de eliminar](evidencias/AD-2.f_delete_despues.png)

He comprobado las tres operaciones desde el menú de mi aplicación Java y he verificado los cambios en phpMyAdmin.

El método executeUpdate() permite comprobar si las operaciones han afectado a alguna fila de la base de datos.

## AD-2.g - Objetos para almacenar los resultados

He creado las clases Categoria y Videojuego para representar los datos de las tablas de mi base de datos mediante objetos Java.

Ambas clases tienen atributos privados, un constructor vacío, un constructor completo, getters, setters y el método toString().

También he añadido el atributo activa a Categoria para indicar si una categoría está disponible en el catálogo.

### Correspondencia entre la base de datos y Java

| Tabla | Columna | Tipo SQL | Clase Java | Atributo | Tipo Java |
|---|---|---|---|---|---|
| categorias | id | INT | Categoria | id | int |
| categorias | nombre | VARCHAR | Categoria | nombre | String |
| categorias | descripcion | VARCHAR | Categoria | descripcion | String |
| categorias | activa | BOOLEAN | Categoria | activa | boolean |
| videojuegos | id | INT | Videojuego | id | int |
| videojuegos | titulo | VARCHAR | Videojuego | titulo | String |
| videojuegos | plataforma | VARCHAR | Videojuego | plataforma | String |
| videojuegos | precio | DECIMAL | Videojuego | precio | BigDecimal |
| videojuegos | stock | INT | Videojuego | stock | int |
| videojuegos | id_categoria | INT | Videojuego | idCategoria | int |

### Mapeo de los datos

He creado un método mapear() en cada DAO para convertir las filas obtenidas de la base de datos en objetos Java. Para ello utilizo los métodos getInt(), getString(), getBigDecimal() y getBoolean() según el tipo de dato.

De esta forma podré reutilizar el mismo método en las consultas sin tener que repetir el código.

### Gestión de valores nulos

La descripción de una categoría es opcional y puede contener un valor nulo. Cuando esto ocurre, getString() devuelve null.

En el método toString() de Categoria compruebo si la descripción es nula para mostrar el mensaje "Sin descripción".

También he adaptado el método insertar() de VideojuegoDAO para que reciba un objeto Videojuego en lugar de recibir todos sus datos por separado.

## AD-2.h - Realizar consultas

He añadido varios métodos a los DAO para consultar los datos de mi tienda de videojuegos.

Para realizar las consultas he utilizado executeQuery(), que devuelve un ResultSet. Mediante un bucle while y el método next() recorro las filas y utilizo el método mapear() para convertirlas en objetos Java.

### Consultas realizadas

| Método | Función |
|---|---|
| listarTodos() | Muestra todos los videojuegos. |
| listarPorPlataforma() | Muestra los videojuegos de una plataforma concreta. |
| buscarPorId() | Busca un videojuego mediante su identificador. |
| contarPorPlataforma() | Cuenta los videojuegos de cada plataforma. |
| listarConCategoria() | Muestra los videojuegos junto al nombre de su categoría. |
| CategoriaDAO.listarTodos() | Muestra todas las categorías. |

En las consultas filtradas he utilizado PreparedStatement con parámetros para introducir los valores de búsqueda.

Cuando una consulta por plataforma no encuentra resultados, devuelve una lista vacía. Para buscar un videojuego por su identificador utilizo Optional, que me permite comprobar si existe o no.

En la consulta agregada he utilizado COUNT y GROUP BY para contar los videojuegos de cada plataforma. Devuelvo un Map para guardar el nombre de la plataforma y la cantidad de videojuegos.

En la consulta con JOIN devuelvo una lista de cadenas porque necesito mostrar información de las dos tablas en una misma línea.

He comprobado el funcionamiento de todas las consultas desde el menú de mi aplicación Java.

### Evidencia

![Consultas desde Java](evidencias/AD-2.h_consultas.png)

## AD-2.i - Liberación eficiente de recursos

He utilizado try-with-resources en los métodos de mis DAO para cerrar automáticamente los recursos de la base de datos.

### Fragmento de código

Ejemplo del método listarTodos() de VideojuegoDAO:

```java
// Abrimos la conexion, preparamos la consulta y obtenemos los resultados
try (Connection con = ConexionBD.conectar();
     PreparedStatement ps = con.prepareStatement(sql);
     ResultSet rs = ps.executeQuery()) {

    // Convertimos cada fila en un objeto Videojuego
    while (rs.next()) {
        lista.add(mapear(rs));
    }
}
// Al terminar el bloque se cierran los tres recursos
```

### Explicación

Los objetos que se utilizan dentro de un try-with-resources deben implementar la interfaz AutoCloseable.
Java se encarga de cerrarlos automáticamente, incluso cuando se produce una excepción.
Los recursos se cierran en orden inverso al que se han abierto.
Si en un servidor con 2.000 usuarios concurrentes no cerramos las conexiones, estas se irían acumulando.
El servidor podría alcanzar su límite de conexiones, funcionar más lentamente e impedir que otros usuarios accedan a la base de datos.

### Comprobación del cierre

He creado la clase DemoRecursos para comprobar el estado de Connection, PreparedStatement y ResultSet mediante el método isClosed().

Dentro del try los tres recursos están abiertos y, al salir, los tres aparecen cerrados.

### Evidencia

![Comprobación del cierre de recursos](evidencias/AD-2.i_cierre.png)

## AD-2.j - Gestionar las transacciones

He creado la clase TiendaTransacciones para registrar una nueva categoría y un videojuego que pertenece a ella dentro de una misma transacción.

He utilizado setAutoCommit(false) para desactivar la confirmación automática, commit() para guardar los cambios y rollback() para deshacerlos si ocurre un error.

También he añadido un parámetro llamado forzarError para provocar un fallo entre las dos operaciones y comprobar que la transacción funciona correctamente.

### Importancia del rollback

El rollback es importante porque permite deshacer los cambios cuando ocurre un error durante una transacción.
En mi proyecto evita que se guarde una categoría si falla la operación de registrar su videojuego.
De esta forma no quedan operaciones a medias en la base de datos.
Esto ayuda a mantener los datos correctos y evita problemas en la aplicación.

### Evidencias

**Transacción correcta (commit)**

![Transacción correcta](evidencias/AD-2.j_commit.png)

**Transacción con fallo (rollback)**

![Transacción con fallo](evidencias/AD-2.j_rollback.png)

## Actividad opcional - Procedimientos almacenados

He creado un procedimiento almacenado en MariaDB llamado sp_contar_por_plataforma, que permite contar los videojuegos de una plataforma determinada.

El procedimiento recibe la plataforma mediante un parámetro de entrada (IN) y devuelve el número de videojuegos mediante un parámetro de salida (OUT).

Para llamarlo desde Java he utilizado CallableStatement. He utilizado registerOutParameter() para indicar el tipo del parámetro de salida y getInt() para recuperar el resultado.

He comprobado su funcionamiento desde el menú de mi aplicación.

### Evidencia

![Procedimiento almacenado](evidencias/AD-2_opcional_procedimiento.png)