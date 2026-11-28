<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
if (session.getAttribute("usuarioId") == null) {
    response.sendRedirect(request.getContextPath() + "/login.jsp");
    return;
}
%>
<!DOCTYPE html><html lang="pt-BR"><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1">
<title>Painel | Sistema IMC</title><link rel="stylesheet" href="css/style.css"></head>
<body><main class="container">
<header class="top"><div><h1>Olá, <%= session.getAttribute("usuarioNome") %>!</h1><p class="muted">Bem-vindo ao seu acompanhamento de IMC.</p></div><a href="sair">Sair</a></header>
<section class="grid">
<a class="card action" href="calcular-imc.jsp"><h2>Registrar IMC</h2><p>Informe seu peso e sua altura.</p></a>
<a class="card action" href="relatorio"><h2>Meu histórico</h2><p>Consulte seus registros anteriores.</p></a>
</section>
</main></body></html>
