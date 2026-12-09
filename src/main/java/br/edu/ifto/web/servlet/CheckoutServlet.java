package br.edu.ifto.web.servlet;

import br.edu.ifto.web.model.Carrinho;
import br.edu.ifto.web.model.ItemCarrinho;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Carrinho carrinho = (Carrinho) request.getSession(false).getAttribute("carrinho");
        List<ItemCarrinho> itens = carrinho.listar();
        request.setAttribute("cliente", request.getSession(false).getAttribute("usuarioLogado"));
        request.setAttribute("itens", itens);
        request.setAttribute("valorTotal", Carrinho.calcularTotal(itens));
        request.getRequestDispatcher("/WEB-INF/views/checkout.jsp").forward(request, response);
    }
}
