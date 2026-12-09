<%@ page session="false" contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setLocale value="pt_BR" />
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Produtos - Loja Web</title>
    <link rel="stylesheet" href="assets/css/style.css">
</head>
<body>
<header class="topo">
    <div class="container topo-conteudo">
        <div><h1>Loja Web</h1></div>
        <nav class="menu">
            <a href="index.jsp">Início</a>
            <a class="ativo" href="produtos">Produtos</a>
            <a href="carrinho">Carrinho</a>
        </nav>
    </div>
</header>

<main class="container secao">
    <div class="titulo-pagina">
        <div>
            <h2>Produtos</h2>
            <p>Escolha os produtos para adicionar ao seu carrinho.</p>
        </div>
    </div>

    <form method="get" action="produtos">
        <label for="filtro">Buscar por nome</label>
        <input id="filtro" name="filtro" value="<c:out value="${filtro}" />">
        <button class="btn btn-primario" type="submit">Buscar</button>
        <a href="produtos">Todos os produtos</a>
    </form>
    <c:if test="${empty produtos}">
        <p class="aviso">Nenhum produto encontrado.</p>
    </c:if>
    <div class="grade-produtos">
        <c:forEach var="produto" items="${produtos}">
            <article class="produto-card">
                <div class="produto-icone">🛍️</div>
                <h3><c:out value="${produto.nome}" /></h3>
                <p class="produto-descricao"><c:out value="${produto.descricao}" /></p>
                <strong class="preco"><fmt:formatNumber value="${produto.preco}" type="currency" /></strong>
                <form action="${pageContext.request.contextPath}/carrinho/itens?id=${produto.id}" method="post">
                    <button class="btn btn-primario btn-bloco" type="submit">Adicionar ao carrinho</button>
                </form>
            </article>
        </c:forEach>
    </div>
</main>

<footer><div class="container">Programação para Web I</div></footer>
</body>
</html>
