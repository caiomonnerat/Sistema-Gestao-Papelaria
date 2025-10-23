<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.sistemamvc.model.Categoria" %>
<%@ page import="java.util.List" %>
<html>
<head>
    <title>Categorias</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/CSS/style.css">
</head>
<body>
<h1>Categorias</h1>
<a href="<%=request.getContextPath()%>/categorias?action=new" class="button">Nova Categoria</a>
<a href="<%=request.getContextPath()%>/index.jsp" class="button">Voltar ao Menu</a>
<table>
    <tr>
        <th>ID</th>
        <th>Nome</th>
        <th>Descrição</th>
        <th>Ações</th>
    </tr>
    <%
        List<Categoria> lista = (List<Categoria>) request.getAttribute("lista");
        if (lista != null) {
            for (Categoria c : lista) {
    %>
    <tr>
        <td><%= c.getId() %></td>
        <td><%= c.getNome() %></td>
        <td><%= c.getDescricao() %></td>
        <td>
            <a href="<%=request.getContextPath()%>/categorias?action=edit&id=<%= c.getId() %>" class="button">Editar</a>
            <a href="<%=request.getContextPath()%>/categorias?action=delete&id=<%= c.getId() %>" class="button">Excluir</a>
        </td>
    </tr>
    <%      }
        }
    %>
</table>
</body>
</html>
