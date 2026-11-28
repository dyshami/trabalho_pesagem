package br.com.faculdade.imc.controller;

import br.com.faculdade.imc.dao.HistoricoIMCDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.SQLException;

@WebServlet("/calcular")
public class CalcularIMCServlet extends HttpServlet {
    private final HistoricoIMCDAO historicoDAO = new HistoricoIMCDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession sessao = req.getSession(false);
        if (sessao == null || sessao.getAttribute("usuarioId") == null) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        try {
            BigDecimal peso = new BigDecimal(req.getParameter("peso").replace(',', '.'));
            BigDecimal altura = new BigDecimal(req.getParameter("altura").replace(',', '.'));

            if (peso.compareTo(new BigDecimal("1")) < 0
                    || peso.compareTo(new BigDecimal("500")) > 0
                    || altura.compareTo(new BigDecimal("0.50")) < 0
                    || altura.compareTo(new BigDecimal("2.80")) > 0) {
                throw new IllegalArgumentException();
            }

            BigDecimal imc = peso.divide(altura.multiply(altura), 2, RoundingMode.HALF_UP);
            long usuarioId = (Long) sessao.getAttribute("usuarioId");
            historicoDAO.inserir(usuarioId, peso, altura, imc);

            req.setAttribute("imc", imc);
            req.setAttribute("classificacao", classificar(imc));
            req.getRequestDispatcher("/resultado.jsp").forward(req, resp);
        } catch (IllegalArgumentException | NullPointerException e) {
            req.setAttribute("erro", "Informe peso e altura válidos.");
            req.getRequestDispatcher("/calcular-imc.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException("Erro ao salvar o cálculo.", e);
        }
    }

    private String classificar(BigDecimal imc) {
        if (imc.compareTo(new BigDecimal("18.5")) < 0) return "Abaixo do peso";
        if (imc.compareTo(new BigDecimal("25")) < 0) return "Peso normal";
        if (imc.compareTo(new BigDecimal("30")) < 0) return "Sobrepeso";
        if (imc.compareTo(new BigDecimal("35")) < 0) return "Obesidade grau I";
        if (imc.compareTo(new BigDecimal("40")) < 0) return "Obesidade grau II";
        return "Obesidade grau III";
    }
}
