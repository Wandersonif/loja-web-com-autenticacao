package br.edu.ifto.web.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;
import br.edu.ifto.web.model.ItemCarrinho;

@WebServlet("/carrinho")
public class CarrinhoServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        List<ItemCarrinho> carrinho = null;
        if (session != null) {
            carrinho = (List<ItemCarrinho>) session.getAttribute("carrinho");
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
            // Mantém a sessão e seus outros atributos.
            session.removeAttribute("carrinho");
        }
        response.setStatus(HttpServletResponse.SC_NO_CONTENT);
    }
}
