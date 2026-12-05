package br.edu.ifto.web.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList;
import br.edu.ifto.web.dao.CarrinhoDAO;
import br.edu.ifto.web.model.ItemCarrinho;

@WebServlet("/carrinho")
public class CarrinhoServlet extends HttpServlet {
    private final CarrinhoDAO carrinhoDAO = new CarrinhoDAO();
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        List<ItemCarrinho> carrinho = new ArrayList<>();
        if (session != null) {
            carrinho = carrinhoDAO.listar(session.getId());
        }
        int quantidadeTotal = 0;
        double valorTotal = 0;
        if (carrinho != null) {
            for (ItemCarrinho item : carrinho) {
                quantidadeTotal += item.getQuantidade();
                valorTotal += item.getSubtotal();
            }
        }
        request.setAttribute("itens", carrinho);
        request.setAttribute("quantidadeTotal", quantidadeTotal);
        request.setAttribute("valorTotal", valorTotal);
        request.getRequestDispatcher("/WEB-INF/views/carrinho.jsp").forward(request, response);
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response) {
        HttpSession session = request.getSession(false);
        if (session != null) {
            // Exclui somente os registros associados à sessão atual.
            carrinhoDAO.limpar(session.getId());
        }
        response.setStatus(HttpServletResponse.SC_NO_CONTENT);
    }
}
