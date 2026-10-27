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
import java.util.ArrayList;
import br.edu.ifto.web.model.Produto;
import br.edu.ifto.web.dao.ProdutoMemoriaRepository;

@WebServlet("/carrinho/itens")
public class CarrinhoItemServlet extends HttpServlet {
    private final ProdutoMemoriaRepository repository = new ProdutoMemoriaRepository();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        int id;
        try {
            id = Integer.parseInt(request.getParameter("id"));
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
        List<ItemCarrinho> carrinho = (List<ItemCarrinho>) session.getAttribute("carrinho");
        if (carrinho == null) {
            carrinho = new ArrayList<>();
            session.setAttribute("carrinho", carrinho);
        }
        ItemCarrinho existente = null;
        for (ItemCarrinho item : carrinho) {
            if (item.getProduto().getId() == id) {
                existente = item;
                break;
            }
        }
        if (existente == null) {
            carrinho.add(new ItemCarrinho(produto));
        } else {
            existente.aumentarQuantidade();
        }
        response.sendRedirect(request.getContextPath() + "/carrinho");
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        int id;
        try {
            id = Integer.parseInt(request.getParameter("id"));
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Informe um id numérico.");
            return;
        }
        HttpSession session = request.getSession(false);
        if (session != null) {
            List<ItemCarrinho> carrinho = (List<ItemCarrinho>) session.getAttribute("carrinho");
            if (carrinho != null) {
                for (int i = 0; i < carrinho.size(); i++) {
                    if (carrinho.get(i).getProduto().getId() == id) {
                        carrinho.remove(i);
                        break;
                    }
                }
            }
        }
        response.setStatus(HttpServletResponse.SC_NO_CONTENT);
    }
}
