# Validação local — Prova 4

Execução com Maven, Java 21, Tomcat 9 e PostgreSQL 16 via Docker Compose.
Os testes HTTP usaram sessões independentes e os formulários e botões foram
exercitados no Chrome.

| Verificação | Resultado |
| --- | --- |
| Maven e Docker Compose | WAR compilado, banco saudável e aplicação em execução |
| Login válido e inválido | Credenciais lidas do PostgreSQL, erro exibido para senha incorreta |
| Listagem | Cinco produtos do PostgreSQL e pesquisa por nome com acento |
| Filtro de autenticação | Rotas protegidas responderam 302 para /login, incluindo POST e DELETE |
| Rotas públicas | Início, login e CSS acessíveis sem autenticação |
| Carrinho | Duas unidades do Mouse e uma do Headset na sessão de Carlos, carrinho de Ana vazio |
| Checkout | Nome e e-mail do cliente, itens, subtotais de R$ 160,00 e R$ 180,00 e total de R$ 340,00 |
| Confirmação | Pedido registrado com duas linhas em pedido_item e carrinho limpo |
| Repetição da confirmação com carrinho vazio | Redirecionamento ao checkout sem nova gravação |
| Falha ao inserir a segunda linha | Rollback do pedido e da primeira linha, carrinho preservado |
| Sessões ativas | Contador incrementou no login e voltou ao valor inicial após os dois logouts |
| Logout | Sessão invalidada, recurso protegido voltou a redirecionar |

Para testar rollback, uma restrição temporária rejeitou quantidade maior que
um. O pedido tinha o Headset (uma unidade) na primeira linha e o Mouse
(duas unidades) na segunda. O checkout retornou HTTP 500 e manteve os
R$ 340,00 no carrinho. A consulta direta ao banco confirmou que o total de
registros permaneceu em um pedido e dois itens da compra anterior. A restrição
de teste foi removida.

As capturas de início, checkout, login após acesso anônimo a /checkout
(HTTP 302 para /login) e confirmação estão em `evidencias/`. A publicação e a
verificação da URL pública no GitHub Codespaces estão pendentes. As capturas
foram feitas no ambiente local.
