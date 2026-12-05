package br.edu.ifto.web.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import br.edu.ifto.web.dao.CarrinhoDAO;
import br.edu.ifto.web.model.Produto;
import br.edu.ifto.web.dao.ProdutoDAO;

@WebServlet("/carrinho/itens")
public class CarrinhoItemServlet extends HttpServlet {
    private final ProdutoDAO repository = new ProdutoDAO();

    private final CarrinhoDAO carrinhoDAO = new CarrinhoDAO();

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
        HttpSession session = request.getSession();
        carrinhoDAO.adicionar(session.getId(), id);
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
        HttpSession session = request.getSession(false);
        if (session != null) {
            carrinhoDAO.remover(session.getId(), id);
        }
        response.setStatus(HttpServletResponse.SC_NO_CONTENT);
    }
}
