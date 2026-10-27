# Loja Web com HttpSession

Atividade prática de Programação para Web I.

## Executar com Docker

```sh
docker compose up --build
```

Acesse http://localhost:8084. Para encerrar, execute `docker compose down`.

## Executar com Maven e Tomcat

Requisitos: Java 21, Maven e Tomcat 10.1/11.

```sh
mvn clean package
```

Gere o WAR atualizado com o comando acima. O WAR antigo do professor era para Tomcat 9 e não deve ser utilizado no Tomcat 10/11.

Copie `target/loja-web-sessao.war` para a pasta `webapps` do Tomcat 10/11.
Acesse http://localhost:8080/loja-web-sessao/.
O projeto utiliza Jakarta Servlet 6.0 (`jakarta.servlet`) e Jakarta Tags 3.0.

## Organização

- Model: Produto e ItemCarrinho, com getters e cálculo do subtotal.
- Repository: lista em memória dos cinco produtos e busca por id.
- Controller: Servlets para listar produtos, visualizar, adicionar, remover e limpar o carrinho.
- View: JSPs com HTML, EL e JSTL, sem scriptlets.

O Servlet coloca os dados de apresentação no request e encaminha para a JSP.
Após adicionar um produto, utiliza redirect para GET /carrinho.
Os botões de remoção e limpeza usam fetch para enviar DELETE.

## Endpoints

| Método | URL | Responsabilidade |
| --- | --- | --- |
| GET | /produtos | Listar os produtos |
| GET | /carrinho | Exibir o carrinho e os totais |
| POST | /carrinho/itens?id=2 | Adicionar Mouse ou aumentar sua quantidade |
| DELETE | /carrinho/itens?id=2 | Remover o item Mouse |
| DELETE | /carrinho | Limpar o carrinho da sessão |

## Por que os carrinhos são independentes?

Cada carrinho é uma lista de ItemCarrinho armazenada no atributo `carrinho`
de uma HttpSession. O servidor mantém os dados da sessão e o navegador envia
um identificador de sessão, normalmente no cookie JSESSIONID, a cada requisição.
Esse identificador permite recuperar o mesmo carrinho ao atualizar a página
ou navegar entre Produtos e Carrinho.

Uma janela anônima utiliza um conjunto de cookies separado da janela normal.
Outro navegador também mantém seus próprios cookies. Por isso, esses acessos
recebem identificadores de sessão diferentes e o servidor recupera listas de
carrinho distintas. Janelas normais do mesmo navegador que compartilham o
cookie da aplicação podem compartilhar o mesmo carrinho.

Não há variável static armazenando carrinhos. Limpar chama apenas
`session.removeAttribute("carrinho")`, preservando os demais atributos da
sessão e os carrinhos de outros usuários. Os dados são temporários e não são
armazenados em banco de dados.

## Continuação da atividade: login com HttpSession

Os **três Servlets originais** (`ProdutoServlet`, `CarrinhoServlet`,
`CarrinhoItemServlet`) foram mantidos. Somente seus imports `javax.servlet`
foram atualizados para `jakarta.servlet` para executar no Tomcat 10/11.
Suas operações e regras de negócio não foram alteradas.

Novos arquivos exigidos pela atividade:
- `model/Usuario.java`
- `dao/UsuarioMemoriaRepository.java`
- `servlet/LoginServlet.java`
- `servlet/LogoutServlet.java`
- `WEB-INF/views/login.jsp` (baseado no modelo do enunciado)

A página inicial `index.jsp` exibe o nome de `sessionScope.usuarioLogado`
com Expression Language e fornece `Entrar`/`Sair`. Estilos adicionais
ficam no final do CSS original.

Contas fictícias para testes:
- carlos@loja.com / 123456
- ana@loja.com / 123456

Requisições:
- `GET /login` apresenta JSP com `forward`
- `POST /login` valida credenciais e cria a sessão ou apresenta erro
- `POST /logout` invalida a sessão e redireciona para a página inicial

**Observação:** o logout invalida a sessão inteira, inclusive o carrinho
anteriormente mantido na mesma `HttpSession`. Isso segue a atividade.
As senhas em texto puro são somente para fins didáticos.
