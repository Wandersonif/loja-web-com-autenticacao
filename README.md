# Loja Web — Programação para Web I

## Atividade atual: PostgreSQL e JDBC

A versão com banco de dados está na pasta **loja-web-jdbc**. Ela mantém o login
com HttpSession e utiliza PostgreSQL, JDBC, ConnectionFactory, DAOs e JavaBeans
para persistir usuários, produtos e itens do carrinho.

### Executar

Na pasta raiz deste repositório:

```sh
cd loja-web-jdbc
docker compose up --build -d
```

Acesse http://localhost:8085.

Contas de demonstração:

| E-mail | Senha |
| --- | --- |
| carlos@loja.com | 123456 |
| ana@loja.com | 123456 |

Para encerrar e manter os dados:

```sh
docker compose down
```

O banco é inicializado automaticamente em um volume novo. A pasta contém
código-fonte, SQL, WAR compilado, instruções detalhadas e resultados dos testes.
O logout limpa o carrinho da sessão atual, preservando os carrinhos de outras
sessões. Consulte [as instruções da versão JDBC](loja-web-jdbc/README.md) e
[o relatório de testes](loja-web-jdbc/TESTES.md).

## Versão anterior

A pasta **loja-web-sessao**, quando presente, corresponde à atividade anterior
com autenticação e armazenamento em memória. Para a atividade de banco de
dados, utilize **loja-web-jdbc**.
