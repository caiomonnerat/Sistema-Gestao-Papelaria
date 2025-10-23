<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.sistemamvc.model.Usuario" %>
<%@ page import="java.util.List" %>
<html>
<head>
    <title>Usuarios</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/CSS/style.css">
</head>
<body>
<h1>Usuarios</h1>
<a href="usuarios?action=new" class="button">Novo Usuario</a>
<a href="<%=request.getContextPath()%>/index.jsp" class="button">Voltar ao Menu</a>
<table>
    <tr>
        <th>ID</th>
        <th>Nome</th>
        <th>Email</th>
        <th>Perfil</th>
        <th>Ações</th>
    </tr>
    <%
        List<Usuario> lista = (List<Usuario>) request.getAttribute("lista");
        if (lista != null) {
            for (Usuario u : lista) {
    %>
    <tr>
        <td><%= u.getId() %></td>
        <td><%= u.getNome() %></td>
        <td><%= u.getEmail() %></td>
        <td><%= u.getPerfil() != null ? u.getPerfil().name() : "" %></td>
        <td>
            <a href="usuarios?action=edit&id=<%= u.getId() %>" class="button">Editar</a>
            <a href="usuarios?action=delete&id=<%= u.getId() %>" class="button">Excluir</a>
        </td>
    </tr>
    <%      }
        }
    %>
</table>
</body>
</html>
