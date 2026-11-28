<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
if (session.getAttribute("usuarioId") == null) { response.sendRedirect(request.getContextPath() + "/login.jsp"); return; }
if (request.getAttribute("imc") == null) { response.sendRedirect(request.getContextPath() + "/calcular-imc.jsp"); return; }
%>
<!DOCTYPE html><html lang="pt-BR"><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1">
<title>Resultado | Sistema IMC</title><link rel="stylesheet" href="css/style.css"></head>
<body><main class="container card narrow center"><h1>Seu resultado</h1>
<p class="muted">Índice de Massa Corporal</p><p class="imc"><%= request.getAttribute("imc") %></p>
<h2><%= request.getAttribute("classificacao") %></h2>
<p class="muted">O resultado é uma referência geral para adultos e não substitui avaliação profissional.</p>
<a class="button-link" href="calcular-imc.jsp">Novo registro</a>
<p><a href="relatorio">Ver histórico</a></p><p><a href="dashboard.jsp">Painel</a></p>
</main></body></html>
