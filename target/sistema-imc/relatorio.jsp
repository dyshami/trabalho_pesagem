<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List,br.com.faculdade.imc.dao.HistoricoIMCDAO" %>
<%
if (session.getAttribute("usuarioId") == null) { response.sendRedirect(request.getContextPath() + "/login.jsp"); return; }
List<HistoricoIMCDAO.RegistroIMC> registros =
    (List<HistoricoIMCDAO.RegistroIMC>) request.getAttribute("registros");
%>
<!DOCTYPE html><html lang="pt-BR"><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1">
<title>Histórico | Sistema IMC</title><link rel="stylesheet" href="css/style.css"></head>
<body><main class="container"><header class="top"><h1>Meu histórico de IMC</h1><a href="dashboard.jsp">Voltar ao painel</a></header>
<div class="card table-wrap"><table><thead><tr><th>Data</th><th>Peso (kg)</th><th>Altura (m)</th><th>IMC</th></tr></thead><tbody>
<% if (registros == null || registros.isEmpty()) { %>
<tr><td colspan="4" class="center">Você ainda não possui registros.</td></tr>
<% } else { for (HistoricoIMCDAO.RegistroIMC r : registros) { %>
<tr><td><%= r.dataRegistro() %></td><td><%= r.peso() %></td><td><%= r.altura() %></td><td><strong><%= r.imc() %></strong></td></tr>
<% } } %>
</tbody></table></div><p><a class="button-link" href="calcular-imc.jsp">Adicionar registro</a></p>
</main></body></html>
