CREATE EXTENSION IF NOT EXISTS pgcrypto;

CREATE TABLE usuario (
    id INTEGER PRIMARY KEY,
    nome VARCHAR(120) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    senha TEXT NOT NULL,
    ativo BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE produto (
    id INTEGER PRIMARY KEY,
    nome VARCHAR(120) NOT NULL,
    descricao VARCHAR(255) NOT NULL,
    preco NUMERIC(12, 2) NOT NULL CHECK (preco >= 0),
    ativo BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE pedido (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    usuario_id INTEGER NOT NULL REFERENCES usuario(id),
    data_hora TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    total NUMERIC(14, 2) NOT NULL CHECK (total >= 0)
);

CREATE TABLE pedido_item (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    pedido_id INTEGER NOT NULL REFERENCES pedido(id),
    produto_id INTEGER NOT NULL REFERENCES produto(id),
    quantidade INTEGER NOT NULL CHECK (quantidade > 0),
    preco_unitario NUMERIC(12, 2) NOT NULL CHECK (preco_unitario >= 0),
    UNIQUE (pedido_id, produto_id)
);

INSERT INTO usuario (id, nome, email, senha) VALUES
(1, 'Carlos Lima', 'carlos@loja.com', crypt('123456', gen_salt('bf'))),
(2, 'Ana Beatriz Santos', 'ana@loja.com', crypt('123456', gen_salt('bf')));

INSERT INTO produto (id, nome, descricao, preco) VALUES
(1, 'Notebook', 'Notebook para trabalho e estudos.', 3500.00),
(2, 'Mouse', 'Mouse óptico USB.', 80.00),
(3, 'Teclado Mecânico', 'Teclado mecânico para produtividade.', 250.00),
(4, 'Monitor', 'Monitor para estação de trabalho.', 1200.00),
(5, 'Headset', 'Headset para aulas e reuniões.', 180.00);
