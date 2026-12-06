-- Criterio e: estructura de la base de datos MariaDB
-- Una categoria puede tener varios videojuegos

DROP TABLE IF EXISTS videojuegos;
DROP TABLE IF EXISTS categorias;

CREATE TABLE categorias (
id INT AUTO_INCREMENT PRIMARY KEY,
nombre VARCHAR(80) NOT NULL UNIQUE,
descripcion VARCHAR(150),
activa BOOLEAN NOT NULL DEFAULT TRUE
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE videojuegos (
 id INT AUTO_INCREMENT PRIMARY KEY,
 titulo VARCHAR(100) NOT NULL,
 plataforma VARCHAR(40) NOT NULL,
 precio DECIMAL(6,2) NOT NULL,
 stock INT NOT NULL DEFAULT 0,
 id_categoria INT NOT NULL,
CONSTRAINT ck_videojuegos_precio CHECK (precio >= 0),
CONSTRAINT ck_videojuegos_stock CHECK (stock >= 0),
CONSTRAINT fk_videojuegos_categoria FOREIGN KEY (id_categoria)
REFERENCES categorias (id)
ON UPDATE CASCADE
ON DELETE RESTRICT
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;