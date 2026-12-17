CREATE TABLE IF NOT EXISTS juegos_jdbc (
    id             INTEGER PRIMARY KEY AUTOINCREMENT,
    titulo         TEXT    NOT NULL,
    genero         TEXT    NOT NULL,
    precio         NUMERIC NOT NULL CHECK (precio >= 0),
    desarrolladora TEXT    NOT NULL
);
