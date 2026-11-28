<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Entrar | Sistema IMC</title><link rel="stylesheet" href="css/style.css">
</head>
<body>
<main class="container card narrow">
    <h1>Sistema IMC</h1><p class="muted">Entre para registrar e acompanhar seu histórico.</p>
    <% if ("sucesso".equals(request.getParameter("cadastro"))) { %>
        <p class="success">Conta criada! Faça seu login.</p>
    <% } %>
    <% if (request.getAttribute("erro") != null) { %>
        <p class="error"><%= request.getAttribute("erro") %></p>
    <% } %>
    <form action="login" method="post">
        <label for="login">Login</label><input id="login" name="login" required maxlength="50">
        <label for="senha">Senha</label><input id="senha" name="senha" type="password" required>
        <button type="submit">Entrar</button>
    </form>
    <p class="center">Ainda não tem conta? <a href="cadastro.jsp">Criar conta</a></p>
</main>
</body></html>
