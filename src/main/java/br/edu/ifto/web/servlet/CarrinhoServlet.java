package br.edu.ifto.web.servlet;

import br.edu.ifto.web.model.Carrinho;
import br.edu.ifto.web.model.ItemCarrinho;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/carrinho")
public class CarrinhoServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Carrinho carrinho = (Carrinho) request.getSession(false).getAttribute("carrinho");
        List<ItemCarrinho> itens = carrinho.listar();
        int quantidade = 0;
        for (ItemCarrinho item : itens) {
            quantidade += item.getQuantidade();
        }
        request.setAttribute("itens", itens);
        request.setAttribute("quantidadeTotal", quantidade);
        request.setAttribute("valorTotal", Carrinho.calcularTotal(itens));
        request.getRequestDispatcher("/WEB-INF/views/carrinho.jsp").forward(request, response);
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response) {
        Carrinho carrinho = (Carrinho) request.getSession(false).getAttribute("carrinho");
        carrinho.limpar();
        response.setStatus(HttpServletResponse.SC_NO_CONTENT);
    }
}
