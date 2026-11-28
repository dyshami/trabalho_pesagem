package br.com.faculdade.imc.controller;

import br.com.faculdade.imc.dao.UsuarioDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import org.mindrot.jbcrypt.BCrypt;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String login = req.getParameter("login");
        String senha = req.getParameter("senha");

        try {
            var usuario = usuarioDAO.buscarPorLogin(login == null ? "" : login.trim());
            if (usuario.isPresent() && senha != null
                    && BCrypt.checkpw(senha, usuario.get().senhaHash())) {
                HttpSession sessao = req.getSession(true);
                sessao.setAttribute("usuarioId", usuario.get().id());
                sessao.setAttribute("usuarioNome", usuario.get().nome());
                resp.sendRedirect(req.getContextPath() + "/dashboard.jsp");
            } else {
                req.setAttribute("erro", "Login ou senha inválidos.");
                req.getRequestDispatcher("/login.jsp").forward(req, resp);
            }
        } catch (SQLException e) {
            throw new ServletException("Erro ao consultar usuário.", e);
        }
    }
}
