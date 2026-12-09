<%@ page session="false" contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Pedido - Loja Web</title>
    <link rel="stylesheet" href="assets/css/style.css">
</head>
<body>
<header class="topo">
    <div class="container topo-conteudo">
        <h1>Loja Web</h1>
        <nav class="menu">
            <a href="./">Início</a>
            <a href="produtos">Produtos</a>
            <a href="carrinho">Carrinho</a>
        </nav>
    </div>
</header>
<main class="container secao">
    <section class="card">
        <c:choose>
            <c:when test="${not empty pedidoId}">
                <h2>Pedido confirmado!</h2>
                <p>Seu pedido nº <c:out value="${pedidoId}" /> foi registrado.</p>
            </c:when>
            <c:otherwise>
                <h2>Nenhum pedido confirmado nesta sessão</h2>
            </c:otherwise>
        </c:choose>
        <a class="btn btn-primario" href="produtos">Ver produtos</a>
    </section>
</main>
<footer><div class="container">Programação para Web I</div></footer>
</body>
</html>
