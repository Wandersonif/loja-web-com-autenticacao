CREATE TABLE usuarios (
    id INTEGER PRIMARY KEY,
    nome VARCHAR(120) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    senha VARCHAR(120) NOT NULL
);

INSERT INTO usuarios (id, nome, email, senha) VALUES
(1, 'Carlos Lima', 'carlos@loja.com', '123456'),
(2, 'Ana Beatriz Santos', 'ana@loja.com', '123456');
