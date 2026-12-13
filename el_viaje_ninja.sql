CREATE DATABASE IF NOT EXISTS el_viaje_ninja
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE el_viaje_ninja;

DROP TABLE IF EXISTS mision;
DROP TABLE IF EXISTS ninja;

CREATE TABLE ninja (
    id_ninja INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    rango VARCHAR(50) NOT NULL,
    aldea VARCHAR(100) NOT NULL,
    presupuesto DECIMAL(12, 2) NOT NULL
);

CREATE TABLE mision (
    id_mision INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(150) NOT NULL,
    tipo VARCHAR(20) NOT NULL,
    recompensa_base DECIMAL(12, 2) NOT NULL,
    estado VARCHAR(20) NOT NULL DEFAULT 'Pendiente',
    aldea_destino VARCHAR(100) NULL,
    distancia_km DOUBLE NULL,
    id_ninja INT NOT NULL,
    CONSTRAINT fk_mision_ninja
        FOREIGN KEY (id_ninja) REFERENCES ninja (id_ninja)
        ON DELETE RESTRICT
        ON UPDATE CASCADE
);

INSERT INTO ninja (nombre, rango, aldea, presupuesto) VALUES
    ('Naruto Uzumaki', 'Genin', 'Konoha', 50000.00),
    ('Kakashi Hatake', 'Jonin', 'Konoha', 150000.00),
    ('Sakura Haruno', 'Chunin', 'Konoha', 80000.00);
