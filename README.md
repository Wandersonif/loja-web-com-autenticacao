# Prova 4 — Loja Web

**Aluno:** Wanderson Morais  
**Disciplina:** Programação para Web I — IFTO

Evolução da loja JDBC das atividades anteriores. O PostgreSQL guarda usuários,
produtos e pedidos. Durante a compra, a HttpSession guarda o carrinho. O pedido
e seus itens são gravados juntos em uma transação JDBC.

## Executar no GitHub Codespaces

1. No GitHub, selecione a branch `prova-4`, abra **Code → Codespaces** e crie um
   ambiente usando a configuração **Prova 4 - Loja Web**.
2. O Dev Container executa `docker compose up --build -d` ao iniciar.
   Se precisar repetir o comando, rode-o na raiz do projeto.
3. Na aba **Ports**, aguarde a porta **8086**. Ao lado da porta, selecione
   **Port Visibility → Public** e copie o endereço encaminhado. O PostgreSQL
   usa a rede interna do Compose.
4. Abra o endereço em janela anônima. Verifique a página inicial e acesse
   `/checkout` sem login para confirmar que a aplicação redireciona a `/login`.
   Mantenha o Codespace em execução durante a avaliação.

Localmente, na raiz do projeto, rode `docker compose up --build -d` e acesse
http://localhost:8086. `docker compose down` para os serviços e mantém o volume
do banco. Um volume novo recebe as tabelas e os dados didáticos de
`src/main/resources/db/init.sql`. O projeto usa Java 21, Maven, Tomcat 9 e
PostgreSQL 16. A compilação gera `target/loja-web-prova-4.war` no estágio Maven.

## Contas de demonstração

| Usuário | E-mail | Senha |
| --- | --- | --- |
| Carlos Lima | carlos@loja.com | 123456 |
| Ana Beatriz Santos | ana@loja.com | 123456 |

O PostgreSQL guarda hashes das senhas de demonstração usando `pgcrypto`.
A sessão guarda o JavaBean do usuário sem a senha.

## Endpoints principais

| Método | Endpoint | Uso |
| --- | --- | --- |
| GET | `/` | Início, saudação e informações dos listeners |
| GET / POST | `/login` | Exibir formulário e validar credenciais |
| POST | `/logout` | Invalidar a sessão |
| GET | `/produtos` | Consultar produtos ativos e filtrar por nome |
| GET / DELETE | `/carrinho` | Exibir ou limpar o carrinho |
| POST / DELETE | `/carrinho/itens?id=2` | Adicionar ou remover o Mouse |
| GET | `/checkout` | Revisar cliente, itens e total |
| POST / GET | `/pedidos` | Gravar pedido e exibir confirmação |

## Testar o fechamento do pedido

1. Entre como Carlos. Adicione duas unidades de Mouse e uma de Headset.
2. Clique em **Finalizar compra** no carrinho. O checkout deve mostrar o
   e-mail de Carlos, os subtotais de R$ 160,00 e R$ 180,00 e o total de R$ 340,00.
3. Confirme o pedido. Anote o número apresentado e abra o carrinho vazio.
4. Para conferir a gravação, execute `docker compose exec db psql -U aluno -d loja_prova4`
   e consulte as tabelas:

   ```sql
   SELECT id, usuario_id, data_hora, total FROM pedido ORDER BY id;
   SELECT pedido_id, produto_id, quantidade, preco_unitario FROM pedido_item ORDER BY id;
   ```

5. Clique em **Sair**. Acesse `/pedidos` novamente para ver o redirecionamento
   ao login. O pedido confirmado continua no banco.

O `web.xml` aplica o EncodingFilter antes do AutenticacaoFilter. O filtro de
autenticação consulta a sessão existente. Os listeners validam a conexão no
início e atualizam o contador de sessões com AtomicInteger. O PedidoDAO usa
a mesma conexão para inserir o pedido e todos os itens. Se uma inserção falhar,
o DAO chama rollback e a página de checkout preserva os itens.
