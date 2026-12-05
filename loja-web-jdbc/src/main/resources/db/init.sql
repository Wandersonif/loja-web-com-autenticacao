CREATE TABLE produtos (
    id INTEGER PRIMARY KEY,
    nome VARCHAR(120) NOT NULL,
    descricao VARCHAR(255) NOT NULL,
    preco NUMERIC(10, 2) NOT NULL CHECK (preco >= 0)
);

CREATE TABLE itens_carrinho (
    sessao_id VARCHAR(128) NOT NULL,
    produto_id INTEGER NOT NULL REFERENCES produtos(id),
    quantidade INTEGER NOT NULL CHECK (quantidade > 0),
    PRIMARY KEY (sessao_id, produto_id)
);

INSERT INTO produtos (id, nome, descricao, preco) VALUES
(1, 'Notebook', 'Notebook para trabalho e estudos.', 3500.00),
(2, 'Mouse', 'Mouse óptico USB.', 80.00),
(3, 'Teclado Mecânico', 'Teclado mecânico para produtividade.', 250.00),
(4, 'Monitor', 'Monitor para estação de trabalho.', 1200.00),
(5, 'Headset', 'Headset para aulas e reuniões.', 180.00);
