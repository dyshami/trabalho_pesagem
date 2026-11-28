<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html><html lang="pt-BR"><head>
<meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1">
<title>Criar conta | Sistema IMC</title><link rel="stylesheet" href="css/style.css"></head>
<body><main class="container card narrow">
<h1>Criar conta</h1>
<% if (request.getAttribute("erro") != null) { %><p class="error"><%= request.getAttribute("erro") %></p><% } %>
<form action="cadastro" method="post">
<label for="nome">Nome</label><input id="nome" name="nome" required maxlength="100">
<label for="email">E-mail</label><input id="email" name="email" type="email" required maxlength="150">
<label for="login">Login</label><input id="login" name="login" required maxlength="50">
<label for="senha">Senha (mínimo 8 caracteres)</label><input id="senha" name="senha" type="password" minlength="8" required>
<button type="submit">Criar conta</button>
</form><p class="center"><a href="login.jsp">Voltar ao login</a></p>
</main></body></html>
