-- Datos iniciales de la tienda de videojuegos

INSERT INTO categorias (nombre, descripcion)
VALUES ('RPG', 'Juegos de rol');

INSERT INTO categorias (nombre, descripcion)
VALUES ('Deportes', 'Juegos deportivos');

INSERT INTO categorias (nombre, descripcion)
VALUES ('Sandbox', 'Juegos de mundo abierto y construccion');

INSERT INTO categorias (nombre, descripcion)
VALUES ('Carreras', 'Juegos de conduccion');

INSERT INTO videojuegos (titulo, plataforma, precio, stock, id_categoria)
VALUES ('Elden Ring', 'PS5', 59.99, 8, 1);

INSERT INTO videojuegos (titulo, plataforma, precio, stock, id_categoria)
VALUES ('Skyrim', 'PC', 29.99, 10, 1);

INSERT INTO videojuegos (titulo, plataforma, precio, stock, id_categoria)
VALUES ('EA Sports FC 26', 'PS5', 69.99, 12, 2);

INSERT INTO videojuegos (titulo, plataforma, precio, stock, id_categoria)
VALUES ('Minecraft', 'PC', 29.99, 15, 3);

INSERT INTO videojuegos (titulo, plataforma, precio, stock, id_categoria)
VALUES ('Forza Horizon 5', 'Xbox', 49.99, 10, 4);

INSERT INTO videojuegos (titulo, plataforma, precio, stock, id_categoria)
VALUES ('Cyberpunk 2077', 'PC', 39.99, 5, 1);