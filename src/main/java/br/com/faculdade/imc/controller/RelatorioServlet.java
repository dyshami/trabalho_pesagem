package br.com.faculdade.imc.controller;

import br.com.faculdade.imc.dao.HistoricoIMCDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/relatorio")
public class RelatorioServlet extends HttpServlet {
    private final HistoricoIMCDAO historicoDAO = new HistoricoIMCDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession sessao = req.getSession(false);
        if (sessao == null || sessao.getAttribute("usuarioId") == null) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }
        try {
            long usuarioId = (Long) sessao.getAttribute("usuarioId");
            req.setAttribute("registros", historicoDAO.listarPorUsuario(usuarioId));
            req.getRequestDispatcher("/relatorio.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException("Erro ao consultar histórico.", e);
        }
    }
}
