# Loja Web com PostgreSQL, JDBC e autenticação

Atividade prática de Programação para Web I — Módulo 3.
Evolução da loja com autenticação da atividade anterior, com persistência em PostgreSQL.

## Executar

Requisitos: Docker e Docker Compose.
Na pasta que contém este README, execute:

```sh
docker compose up --build -d
```

Acesse http://localhost:8085. O Compose inicia o PostgreSQL, cria as tabelas,
cadastra os cinco produtos e os dois usuários iniciais e inicia o Tomcat após o banco estar pronto.

Para encerrar, mantendo os dados:

```sh
docker compose down
```

Os dados ficam no volume `pgdata`. Os scripts `src/main/resources/db/init.sql` e `src/main/resources/db/usuarios.sql`
são executados somente na primeira inicialização de um volume vazio.
Não é necessário instalar Java, Maven ou PostgreSQL no computador para executar
com Docker: as imagens fornecem Java 21, Maven, Tomcat 9 e PostgreSQL 16.

### Maven e Tomcat fora do Docker

Com Java 21 e Maven, execute `mvn clean package`. Configure um PostgreSQL com o
scripts `src/main/resources/db/init.sql` e `src/main/resources/db/usuarios.sql` e copie `target/loja-web-jdbc.war` para
`webapps` do Tomcat 9. O WAR pronto também está em `dist/loja-web-jdbc.war`.
Nesse modo, o endereço é http://localhost:8080/loja-web-jdbc/.

A ConnectionFactory lê `DB_HOST`, `DB_PORT`, `DB_NAME`, `DB_USER` e `DB_PASSWORD`.
Os valores locais padrão são `localhost`, `5432`, `loja`, `aluno` e `aluno123`.
No Compose, `DB_HOST` é `db`, o nome do serviço PostgreSQL.

## Organização

- **JavaBeans:** Produto, ItemCarrinho e Usuario, com atributos privados, construtor sem
  argumentos, getters e setters.
- **ConnectionFactory:** carrega o driver PostgreSQL e abre conexões JDBC.
- **ProdutoDAO:** consulta os produtos, busca por id e filtra por nome.
- **UsuarioDAO:** autentica por e-mail e senha consultando a tabela usuarios.
- **CarrinhoDAO:** insere, consulta, atualiza quantidades, remove e limpa itens.
- **Servlets:** recebem os parâmetros HTTP, utilizam os DAOs e encaminham dados
  no request para as JSPs. Após o POST, há redirect para GET /carrinho.
- **JSPs:** apresentam os dados com HTML, EL e JSTL, sem scriptlets.

Os DAOs usam Connection, PreparedStatement e ResultSet, com fechamento dos
recursos por try-with-resources, seguindo a estrutura do exemplo da etapa 5.
Os parâmetros são vinculados ao PreparedStatement, sem concatenar os valores
enviados pelo usuário ao SQL. A pesquisa por nome segue o exemplo do módulo.

## Banco de dados

`produtos` contém id, nome, descrição e preço. O preço é NUMERIC(10,2) no banco.
`itens_carrinho` contém sessao_id, produto_id e quantidade. A chave primária
composta impede a repetição do mesmo produto no mesmo carrinho. A chave
estrangeira associa cada item a um produto existente. A tabela `usuarios` contém id, nome, e-mail único e senha
das contas de demonstração.

Na inclusão, um UPDATE aumenta a quantidade caso o item já exista; quando
nenhuma linha é atualizada, um INSERT cria o item com quantidade 1. A listagem
usa JOIN para trazer os dados do produto e sua quantidade. Remoção e limpeza
usam DELETE com o identificador da sessão no WHERE.

As listas montadas no DAO servem apenas para transportar os resultados da
consulta até a JSP. Produtos e quantidades são persistidos no PostgreSQL.

## Carrinhos independentes e persistência

O cookie JSESSIONID permite ao Tomcat identificar a HttpSession de cada
navegador. O Servlet obtém session.getId() e o DAO usa esse identificador para
consultar somente as linhas correspondentes em itens_carrinho. O cliente não
envia um identificador de carrinho escolhido por ele nos parâmetros do formulário.

Janelas anônimas e outros navegadores possuem cookies separados e, portanto,
acessam carrinhos diferentes. Limpar um carrinho exclui somente os registros
com seu sessao_id, preservando os carrinhos das outras sessões e os demais
atributos da HttpSession.

Recarregar a página ou navegar entre telas mantém o carrinho. Reiniciar apenas
o PostgreSQL também mantém os registros no volume, e a sessão ainda ativa no
Tomcat continua acessando os mesmos itens. Se a sessão expirar, o usuário
apagar o cookie ou o Tomcat perder a sessão, um novo identificador será usado.
Os registros de sessões expiradas permanecem no banco, mas o login não recupera
carrinhos de sessões encerradas: o carrinho está ligado à sessão, e não à conta.
No logout, os itens da sessão atual são excluídos do banco antes de invalidar
a sessão, mantendo o comportamento da versão anterior.

## Login com dados do banco

A tela de entrada está em `/login`. Contas de demonstração:

| Nome | E-mail | Senha |
| --- | --- | --- |
| Carlos Lima | carlos@loja.com | 123456 |
| Ana Beatriz Santos | ana@loja.com | 123456 |

As contas e senhas didáticas foram mantidas do projeto anterior. A consulta é
parametrizada com PreparedStatement, e o objeto Usuario guardado na sessão não
contém a senha. Não há mais UsuarioMemoriaRepository ou usuários cadastrados
em mapas Java.

No sucesso, o Servlet guarda `usuarioLogado` na HttpSession e redireciona ao
início, que exibe o nome e o botão Sair. Credenciais incorretas fazem forward
para o formulário com mensagem genérica. O e-mail aceita espaços nas pontas e
não diferencia maiúsculas de minúsculas.

O login continua opcional para consultar produtos e usar o carrinho, como na
base recebida. Limpar o carrinho mantém usuarioLogado; sair remove os itens da
sessão atual e invalida a sessão. Outros usuários e carrinhos não são afetados.

### Atualizar um banco da versão anterior sem login

Se o volume já existe e ainda não tem a tabela `usuarios`, execute uma vez,
na pasta do projeto:

```sh
docker compose exec -T db psql -v ON_ERROR_STOP=1 -U aluno -d loja < src/main/resources/db/usuarios.sql
```

Isso acrescenta os usuários sem apagar produtos nem carrinhos. Em um banco
novo, o Compose executa ambos os scripts automaticamente.

## Endpoints

| Método | URL | Operação |
| --- | --- | --- |
| GET | /login | Exibir formulário de entrada |
| POST | /login | Autenticar usuário no PostgreSQL |
| GET ou POST | /logout | Limpar o carrinho atual e encerrar a sessão |
| GET | /produtos | Consultar produtos no banco |
| GET | /produtos?filtro=mouse | Filtrar por nome |
| GET | /carrinho | Consultar itens e calcular totais |
| POST | /carrinho/itens?id=2 | Inserir Mouse ou incrementar quantidade |
| DELETE | /carrinho/itens?id=2 | Excluir Mouse do carrinho atual |
| DELETE | /carrinho | Excluir todos os itens do carrinho atual |

IDs ausentes, não numéricos ou não positivos retornam 400. Na inclusão,
um produto inexistente retorna 404. As exclusões retornam 204. Uma falha no
banco resulta em HTTP 500 com mensagem genérica; os detalhes ficam nos logs
do servidor.
