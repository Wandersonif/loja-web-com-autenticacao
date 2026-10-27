# Alterações mínimas no projeto original do professor

Este ZIP usa os mesmos pacotes e os mesmos três Servlets entregues.

## Servlets existentes preservados
- `ProdutoServlet.java`: só as 6 linhas `import javax.servlet...` → `import jakarta.servlet...`
- `CarrinhoServlet.java`: só as 6 linhas dos imports
- `CarrinhoItemServlet.java`: só as 6 linhas dos imports

**Nenhum método `doGet`, `doPost` ou `doDelete` desses arquivos foi modificado.**

## Arquivos criados para login
- `model/Usuario.java`
- `dao/UsuarioMemoriaRepository.java`
- `servlet/LoginServlet.java` (GET/POST /login)
- `servlet/LogoutServlet.java` (/logout)
- `WEB-INF/views/login.jsp` (modelo do professor com mensagem condicional)

## Arquivos existentes com alterações exigidas
- `index.jsp`: Entrar, saudação pela sessão, Sair
- `assets/css/style.css`: estilos complementares de login
- `pom.xml`: dependência Jakarta Servlet/JSTL para Tomcat 10/11
- `WEB-INF/web.xml`: versão Jakarta
- `produtos.jsp` e `carrinho.jsp`: apenas URIs JSTL
- `Dockerfile`: imagem de Tomcat 9 → 10.1
- `README.md`: instruções da nova atividade

## Artefato antigo
O arquivo `dist/loja-web-sessao.war` não foi incluído porque é
pré-compilado para Tomcat 9. Compile o WAR atualizado com:

    mvn clean package

O arquivo `TESTES.md` permanece como **registro histórico** dos testes
da aplicação original, não sendo prova de testes do novo login.
