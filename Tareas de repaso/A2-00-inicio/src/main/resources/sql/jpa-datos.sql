INSERT OR IGNORE INTO desarrolladoras (id, nombre) VALUES
    (1, 'Estudio Píxel'),
    (2, 'Lumen Games');

INSERT OR IGNORE INTO juegos (id, titulo, genero, precio, desarrolladora_id) VALUES
    (1, 'Rally Nebulosa', 'Carreras', 14.99, 1),
    (2, 'Castillo de Bits', 'Aventura', 9.99, 2),
    (3, 'Órbita Cero', 'Estrategia', 19.99, 1);

INSERT OR IGNORE INTO resenas (id, juego_id, autor, puntuacion, comentario) VALUES
    (1, 1, 'Ana', 5, 'Muy rápido y divertido'),
    (2, 3, 'Leo', 4, 'Hay que pensar cada turno');
