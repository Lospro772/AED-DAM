BEGIN;

DROP TABLE IF EXISTS juegos;

CREATE TABLE juegos (
    id INTEGER PRIMARY KEY,
    nombre TEXT NOT NULL CHECK (length(trim(nombre)) BETWEEN 1 AND 120),
    categoria TEXT NOT NULL CHECK (length(trim(categoria)) BETWEEN 1 AND 60),
    precio_centimos INTEGER NOT NULL CHECK (precio_centimos BETWEEN 0 AND 1000000),
    min_jugadores INTEGER NOT NULL CHECK (min_jugadores BETWEEN 1 AND 20),
    max_jugadores INTEGER NOT NULL CHECK (max_jugadores BETWEEN min_jugadores AND 20),
    duracion_minutos INTEGER NOT NULL CHECK (duracion_minutos BETWEEN 1 AND 600)
) STRICT;

INSERT INTO juegos (
    id, nombre, categoria, precio_centimos, min_jugadores, max_jugadores, duracion_minutos
) VALUES
    (1, 'Isla de Bruma', 'Estrategia', 3500, 2, 4, 75),
    (2, 'Puertos de Bruma', 'Estrategia', 2900, 2, 5, 60),
    (3, 'Misión Lunar', 'Cooperativo', 2900, 1, 4, 45),
    (4, 'Rescate Polar', 'Cooperativo', 4200, 2, 6, 90),
    (5, 'Bosque de Dados', 'Familiar', 1800, 2, 4, 30),
    (6, 'Carrera de Cometas', 'Familiar', 1500, 2, 6, 25),
    (7, 'Enigma de Medianoche', 'Deducción', 2300, 3, 5, 45),
    (8, 'Frontera de Bruma', 'Estrategia', 3100, 2, 4, 60),
    (9, 'Nido de papel', 'Familiar', 1500, 2, 5, 35),
    (10, 'Rutas del viento', 'Estrategia', 2900, 2, 5, 60);

COMMIT;
