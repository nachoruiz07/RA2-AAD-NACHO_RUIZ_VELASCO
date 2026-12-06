-- Ampliacion: procedimiento almacenado

DROP PROCEDURE IF EXISTS sp_contar_por_plataforma;

DELIMITER //

CREATE PROCEDURE sp_contar_por_plataforma(
    IN p_plataforma VARCHAR(40),
    OUT p_total INT
)
BEGIN
SELECT COUNT(*) INTO p_total
FROM videojuegos
WHERE plataforma = p_plataforma;
END //

DELIMITER ;