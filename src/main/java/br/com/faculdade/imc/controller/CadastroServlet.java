package br.com.faculdade.imc.controller;

import br.com.faculdade.imc.dao.UsuarioDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import org.mindrot.jbcrypt.BCrypt;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/cadastro")
public class CadastroServlet extends HttpServlet {
    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String nome = req.getParameter("nome");
        String email = req.getParameter("email");
        String login = req.getParameter("login");
        String senha = req.getParameter("senha");

        if (vazio(nome) || vazio(email) || vazio(login) || senha == null || senha.length() < 8) {
            req.setAttribute("erro", "Preencha todos os campos. A senha deve ter pelo menos 8 caracteres.");
            req.getRequestDispatcher("/cadastro.jsp").forward(req, resp);
            return;
        }

        try {
            String hash = BCrypt.hashpw(senha, BCrypt.gensalt());
            usuarioDAO.inserir(nome.trim(), email.trim(), login.trim(), hash);
            resp.sendRedirect(req.getContextPath() + "/login.jsp?cadastro=sucesso");
        } catch (SQLException e) {
            req.setAttribute("erro", "Não foi possível criar a conta. Verifique se e-mail ou login já existem.");
            req.getRequestDispatcher("/cadastro.jsp").forward(req, resp);
        }
    }

    private boolean vazio(String s) { return s == null || s.isBlank(); }
}
