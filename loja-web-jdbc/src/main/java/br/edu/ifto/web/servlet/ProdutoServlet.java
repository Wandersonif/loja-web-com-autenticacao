package br.edu.ifto.web.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import br.edu.ifto.web.dao.ProdutoDAO;

@WebServlet("/produtos")
public class ProdutoServlet extends HttpServlet {
    private final ProdutoDAO repository = new ProdutoDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("filtro", request.getParameter("filtro"));
        request.setAttribute("produtos", repository.listarPorNome(request.getParameter("filtro")));
        request.getRequestDispatcher("/WEB-INF/views/produtos.jsp").forward(request, response);
    }
}
