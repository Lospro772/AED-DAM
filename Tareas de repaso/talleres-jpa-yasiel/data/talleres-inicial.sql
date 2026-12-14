BEGIN;

DROP TABLE IF EXISTS talleres;

CREATE TABLE talleres (
    id INTEGER PRIMARY KEY,
    nombre TEXT NOT NULL CHECK (length(trim(nombre)) BETWEEN 1 AND 120),
    categoria TEXT NOT NULL CHECK (length(trim(categoria)) BETWEEN 1 AND 60),
    precio_centimos INTEGER NOT NULL CHECK (precio_centimos BETWEEN 0 AND 1000000),
    min_participantes INTEGER NOT NULL CHECK (min_participantes BETWEEN 1 AND 20),
    max_participantes INTEGER NOT NULL CHECK (max_participantes BETWEEN min_participantes AND 20),
    duracion_minutos INTEGER NOT NULL CHECK (duracion_minutos BETWEEN 1 AND 600)
) STRICT;

INSERT INTO talleres (
    id, nombre, categoria, precio_centimos, min_participantes, max_participantes, duracion_minutos
) VALUES
    (1, 'Torno y Arcilla', 'Cerámica', 3100, 2, 8, 75),
    (2, 'Arcilla esmaltada', 'Cerámica', 2500, 3, 8, 60),
    (3, 'Fotografía nocturna', 'Fotografía', 2900, 1, 4, 45),
    (4, 'Retrato en estudio', 'Fotografía', 4200, 2, 6, 90),
    (5, 'Modelado en Arcilla', 'Cerámica', 1800, 2, 5, 45),
    (6, 'Cuaderno japonés', 'Encuadernación', 2700, 2, 6, 25),
    (7, 'Estampación botánica', 'Grabado', 2300, 3, 5, 45),
    (8, 'Arcilla a mano', 'Cerámica', 2500, 2, 8, 60),
    (9, 'Costura copta', 'Encuadernación', 2700, 2, 5, 35),
    (10, 'Esmalte al pincel', 'Cerámica', 3200, 2, 6, 60);

COMMIT;
