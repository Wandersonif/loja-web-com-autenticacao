<%@ page session="false" contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setLocale value="pt_BR" />
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Carrinho - Loja Web</title>
    <link rel="stylesheet" href="assets/css/style.css">
</head>
<body>
<header class="topo">
    <div class="container topo-conteudo">
        <h1>Loja Web</h1>
        <nav class="menu">
            <a href="index.jsp">Início</a>
            <a href="produtos">Produtos</a>
            <a class="ativo" href="carrinho">Carrinho <span class="contador">${quantidadeTotal}</span></a>
        </nav>
    </div>
</header>

<main class="container secao">
    <div class="titulo-pagina">
        <div>
            <h2>Meu carrinho</h2>
            <p>Confira os produtos escolhidos durante sua sessão.</p>
        </div>
    </div>

    <div class="carrinho-layout">
        <section class="carrinho-produtos">
            <c:if test="${empty itens}">
                <p class="aviso">Seu carrinho está vazio. <a href="produtos">Ver produtos</a></p>
            </c:if>
            <c:forEach var="item" items="${itens}">
                <article class="item-carrinho">
                    <div class="item-icone">🛍️</div>
                    <div class="item-info">
                        <h3><c:out value="${item.produto.nome}" /></h3>
                        <span><fmt:formatNumber value="${item.produto.preco}" type="currency" /></span>
                    </div>
                    <div class="quantidade"><span>Quantidade</span><strong>${item.quantidade}</strong></div>
                    <div class="subtotal"><span>Subtotal</span><strong><fmt:formatNumber value="${item.subtotal}" type="currency" /></strong></div>
                    <button class="btn-remover" type="button" onclick="removerItem(${item.produto.id})">Remover</button>
                </article>
            </c:forEach>
        </section>

        <aside class="resumo">
            <h3>Resumo do pedido</h3>
            <div class="resumo-linha"><span>Itens</span><strong>${quantidadeTotal}</strong></div>
            <div class="resumo-linha total"><span>Total</span><strong><fmt:formatNumber value="${valorTotal}" type="currency" /></strong></div>
            <a class="btn btn-secundario btn-bloco" href="produtos">Continuar comprando</a>
            <c:if test="${not empty itens}">
                <a class="btn btn-primario btn-bloco" href="checkout">Finalizar compra</a>
            </c:if>
            <button class="btn btn-perigo btn-bloco" type="button" onclick="limparCarrinho()">Limpar carrinho</button>
        </aside>
    </div>

</main>

<footer><div class="container">Programação para Web I</div></footer>
<script>
    function excluir(url) {
        fetch(url, {method: 'DELETE'})
            .then(function (resposta) {
                if (resposta.redirected) {
                    window.location.href = resposta.url;
                } else if (resposta.ok) {
                    window.location.href = '${pageContext.request.contextPath}/carrinho';
                } else {
                    alert('Não foi possível atualizar o carrinho.');
                }
            })
            .catch(function () {
                alert('Falha na comunicação com o servidor.');
            });
    }
    function removerItem(id) {
        excluir('${pageContext.request.contextPath}/carrinho/itens?id=' + id);
    }
    function limparCarrinho() {
        excluir('${pageContext.request.contextPath}/carrinho');
    }
</script>
</body>
</html>
