package br.edu.ifto.web.servlet;

import br.edu.ifto.web.dao.PedidoDAO;
import br.edu.ifto.web.model.Carrinho;
import br.edu.ifto.web.model.ItemCarrinho;
import br.edu.ifto.web.model.Usuario;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/pedidos")
public class PedidoServlet extends HttpServlet {
    private final PedidoDAO pedidoDAO = new PedidoDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession sessao = request.getSession(false);
        Usuario usuario = (Usuario) sessao.getAttribute("usuarioLogado");
        Carrinho carrinho = (Carrinho) sessao.getAttribute("carrinho");

        synchronized (carrinho) {
            List<ItemCarrinho> itens = carrinho.listar();
            if (!itens.isEmpty()) {
                try {
                    int id = pedidoDAO.gravar(usuario.getId(), itens);
                    carrinho.limpar();
                    sessao.setAttribute("ultimoPedido", id);
                    response.sendRedirect(request.getContextPath() + "/pedidos");
                    return;
                } catch (SQLException | RuntimeException erro) {
                    getServletContext().log("Falha ao registrar pedido.", erro);
                    request.setAttribute("erro", "Não foi possível registrar o pedido. Seu carrinho foi preservado.");
                    request.setAttribute("itens", itens);
                    request.setAttribute("cliente", usuario);
                    request.setAttribute("valorTotal", Carrinho.calcularTotal(itens));
                }
            } else {
                response.sendRedirect(request.getContextPath() + "/checkout");
                return;
            }
        }
        response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        request.getRequestDispatcher("/WEB-INF/views/checkout.jsp").forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("pedidoId", request.getSession(false).getAttribute("ultimoPedido"));
        request.getRequestDispatcher("/WEB-INF/views/pedido.jsp").forward(request, response);
    }
}
