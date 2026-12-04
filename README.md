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