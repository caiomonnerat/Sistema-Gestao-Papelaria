<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.sistemamvc.model.Usuario, com.sistemamvc.model.Perfil" %>
<html>
<head>
    <title>Usuário</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/CSS/style.css" />
</head>
<body>
<%
    Usuario usuario = (Usuario) request.getAttribute("usuario");
    String titulo = (usuario != null) ? "Editar Usuário" : "Novo Usuário";
%>

<h1><%= titulo %></h1>

<form action="usuarios" method="post">
    <input type="hidden" name="id" value="<%= usuario != null ? usuario.getId() : 0 %>" />

    <label>Nome:</label>
    <input type="text" name="nome" value="<%= usuario != null ? usuario.getNome() : "" %>" required />

    <label>Email:</label>
    <input type="email" name="email" value="<%= usuario != null ? usuario.getEmail() : "" %>" required />

    <label>Senha:</label>
    <input type="password" name="senha" value="<%= usuario != null ? usuario.getSenha() : "" %>" required />

    <label>Perfil:</label>
    <select name="perfil" required>
        <option value="">Selecione...</option>
        <option value="ADMIN" <%= usuario != null && usuario.getPerfil() == Perfil.ADMIN ? "selected" : "" %>>ADMIN</option>
        <option value="CLIENTE" <%= usuario != null && usuario.getPerfil() == Perfil.CLIENTE ? "selected" : "" %>>CLIENTE</option>
    </select>

    <button type="submit">Salvar</button>
</form>

<a href="usuarios">Voltar</a>
</body>
</html>
