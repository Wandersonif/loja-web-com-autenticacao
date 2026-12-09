<%@ page session="false" contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Loja Web</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>
<header class="topo">
    <div class="container topo-conteudo">
        <div>
            <h1>Loja Web</h1>
            <span>Programação para Web I</span>
        </div>
        <nav class="menu">
            <a class="ativo" href="${pageContext.request.contextPath}/">Início</a>
            <a href="${pageContext.request.contextPath}/produtos">Produtos</a>
            <a href="${pageContext.request.contextPath}/carrinho">Carrinho</a>
        </nav>
        <div class="usuario-topo">
            <c:choose>
                <c:when test="${not empty requestScope.usuarioLogado}">
                    <span>Olá, <c:out value="${requestScope.usuarioLogado.nome}" />!</span>
                    <form action="${pageContext.request.contextPath}/logout" method="post">
                        <button class="btn btn-secundario" type="submit">Sair</button>
                    </form>
                </c:when>
                <c:otherwise>
                    <a class="btn btn-primario" href="${pageContext.request.contextPath}/login">Entrar</a>
                </c:otherwise>
            </c:choose>
        </div>
    </div>
</header>

<main>
    <section class="hero">
        <div class="container">
            <span class="badge">Projeto Java Web</span>
            <h2>Sua loja de equipamentos de informática</h2>
            <p>Projeto didático para praticar Servlets, JDBC, PostgreSQL, DAO, JSP e EL/JSTL.</p>
            <div class="hero-acoes">
                <a class="btn btn-primario" href="produtos">Ver produtos</a>
                <a class="btn btn-secundario" href="carrinho">Meu carrinho</a>
            </div>
        </div>
    </section>

    <section class="container secao">
        <h2>Conheça a aplicação</h2>
        <div class="cards">
            <article class="card">
                <h3>Produtos</h3>
                <p>Consulte os equipamentos disponíveis na loja.</p>
                <a href="produtos">Ver produtos →</a>
            </article>
            <article class="card">
                <h3>Carrinho</h3>
                <p>Adicione produtos e mantenha suas escolhas durante a sessão.</p>
                <a href="carrinho">Ver carrinho →</a>
            </article>
            <article class="card">
                <h3>Java Web</h3>
                <p>A aplicação utiliza Servlets, JDBC e PostgreSQL para apresentar os produtos e manter o carrinho.</p>
            </article>
        </div>
    </section>
</main>

<footer>
    <div class="container">
        <p>Programação para Web I</p>
        <p>Aplicação iniciada em: <c:out value="${applicationScope.inicioAplicacao}" /></p>
        <p>Sessões ativas: <c:out value="${applicationScope.sessoesAtivas}" /></p>
    </div>
</footer>
</body>
</html>
