package br.edu.ifto.web.servlet;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import br.edu.ifto.web.model.Carrinho;
import br.edu.ifto.web.model.Produto;
import br.edu.ifto.web.dao.ProdutoDAO;

@WebServlet("/carrinho/itens")
public class CarrinhoItemServlet extends HttpServlet {
    private final ProdutoDAO repository = new ProdutoDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        int id;
        try {
            id = Integer.parseInt(request.getParameter("id"));
            if (id <= 0) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "O id deve ser positivo.");
                return;
            }
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Informe um id numérico.");
            return;
        }
        Produto produto = repository.buscarPorId(id);
        if (produto == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "Produto não encontrado.");
            return;
        }
        Carrinho carrinho = (Carrinho) request.getSession(false).getAttribute("carrinho");
        carrinho.adicionar(produto);
        response.sendRedirect(request.getContextPath() + "/carrinho");
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        int id;
        try {
            id = Integer.parseInt(request.getParameter("id"));
            if (id <= 0) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "O id deve ser positivo.");
                return;
            }
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Informe um id numérico.");
            return;
        }
        Carrinho carrinho = (Carrinho) request.getSession(false).getAttribute("carrinho");
        carrinho.remover(id);
        response.setStatus(HttpServletResponse.SC_NO_CONTENT);
    }
}
