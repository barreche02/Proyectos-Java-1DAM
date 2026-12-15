-- Base de datos de la Pokédex
-- Ejecútalo entero en MySQL Workbench con tu usuario root (rayo amarillo).
-- Crea la base de datos, las tablas, unos datos de ejemplo y un usuario
-- que solo puede tocar esta base de datos.

DROP DATABASE IF EXISTS pokedex;
CREATE DATABASE pokedex CHARACTER SET utf8mb4;
USE pokedex;

CREATE TABLE entrenador (
    id     INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(30) NOT NULL UNIQUE
);

CREATE TABLE pokemon (
    id            INT AUTO_INCREMENT PRIMARY KEY,
    numero        INT         NOT NULL,
    nombre        VARCHAR(30) NOT NULL,
    tipo          VARCHAR(15) NOT NULL,
    nivel         INT         NOT NULL,
    legendario    BOOLEAN     NOT NULL DEFAULT FALSE,
    entrenador_id INT         NOT NULL,
    CHECK (nivel BETWEEN 1 AND 100),
    -- Si se borra un entrenador, se borran también sus Pokémon
    FOREIGN KEY (entrenador_id) REFERENCES entrenador(id) ON DELETE CASCADE
);

INSERT INTO entrenador (nombre) VALUES ('Roberto'), ('Lucía');

INSERT INTO pokemon (numero, nombre, tipo, nivel, legendario, entrenador_id) VALUES
    (4,   'Charmander', 'FUEGO',     12, FALSE, 1),
    (25,  'Pikachu',    'ELECTRICO', 15, FALSE, 1),
    (150, 'Mewtwo',     'NORMAL',    70, TRUE,  1),
    (7,   'Squirtle',   'AGUA',      11, FALSE, 2),
    (1,   'Bulbasaur',  'PLANTA',    13, FALSE, 2),
    (50,  'Diglett',    'TIERRA',     9, FALSE, 2);

-- Usuario de prueba solo para este proyecto (la misma contraseña está en Conexion.java)
DROP USER IF EXISTS 'pokedex_app'@'localhost';
CREATE USER 'pokedex_app'@'localhost' IDENTIFIED BY 'Pokedex_Prueba_2026';
GRANT SELECT, INSERT, UPDATE, DELETE ON pokedex.* TO 'pokedex_app'@'localhost';
FLUSH PRIVILEGES;
