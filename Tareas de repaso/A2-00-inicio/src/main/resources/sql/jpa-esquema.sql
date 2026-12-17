CREATE TABLE IF NOT EXISTS desarrolladoras (
    id     INTEGER PRIMARY KEY AUTOINCREMENT,
    nombre TEXT    NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS juegos (
    id                INTEGER PRIMARY KEY AUTOINCREMENT,
    titulo            TEXT    NOT NULL,
    genero            TEXT    NOT NULL,
    precio            NUMERIC NOT NULL CHECK (precio >= 0),
    desarrolladora_id INTEGER NOT NULL REFERENCES desarrolladoras (id)
);

CREATE TABLE IF NOT EXISTS resenas (
    id         INTEGER PRIMARY KEY AUTOINCREMENT,
    juego_id   INTEGER NOT NULL REFERENCES juegos (id) ON DELETE CASCADE,
    autor      TEXT    NOT NULL,
    puntuacion INTEGER NOT NULL CHECK (puntuacion BETWEEN 1 AND 5),
    comentario TEXT
);
