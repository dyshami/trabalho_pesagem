<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
if (session.getAttribute("usuarioId") == null) { response.sendRedirect(request.getContextPath() + "/login.jsp"); return; }
%>
<!DOCTYPE html><html lang="pt-BR"><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1">
<title>Calcular IMC | Sistema IMC</title><link rel="stylesheet" href="css/style.css"></head>
<body><main class="container card narrow"><h1>Registrar IMC</h1>
<% if (request.getAttribute("erro") != null) { %><p class="error"><%= request.getAttribute("erro") %></p><% } %>
<form action="calcular" method="post">
<label for="peso">Peso (kg)</label><input id="peso" name="peso" type="number" min="1" max="500" step="0.01" placeholder="Ex.: 75,5" required>
<label for="altura">Altura (metros)</label><input id="altura" name="altura" type="number" min="0.50" max="2.80" step="0.01" placeholder="Ex.: 1,70" required>
<button type="submit">Calcular e salvar</button>
</form><p class="center"><a href="dashboard.jsp">Voltar ao painel</a></p></main></body></html>
