<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.sistemamvc.model.Produto" %>
<%@ page import="java.util.List" %>
<html>
<head>
    <title>Produtos</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/CSS/style.css">
</head>
<body>
<h1>Produtos</h1>
<a href="produtos?action=new" class="button">Novo Produto</a>
<a href="<%=request.getContextPath()%>/index.jsp" class="button">Voltar ao Menu</a>
<table>
    <tr>
        <th>ID</th>
        <th>Nome</th>
        <th>Preço</th>
        <th>Quantidade</th>
        <th>Marca</th>
        <th>Tipo</th>
        <th>Categoria</th>
        <th>Fornecedor</th>
        <th>Ações</th>
    </tr>
    <%
        List<Produto> lista = (List<Produto>) request.getAttribute("lista");
        if (lista != null) {
            for (Produto p : lista) {
    %>
    <tr>
        <td><%= p.getId() %></td>
        <td><%= p.getNome() %></td>
        <td><%= p.getPreco() %></td>
        <td><%= p.getQuantidade() %></td>
        <td><%= p.getMarca() %></td>
        <td><%= p.getTipo() %></td>
        <td><%= p.getCategoria() != null ? p.getCategoria().getNome() : "" %></td>
        <td><%= p.getFornecedor() != null ? p.getFornecedor().getNome() : "" %></td>
        <td>
            <a href="produtos?action=edit&id=<%= p.getId() %>" class="button">Editar</a>
            <a href="produtos?action=delete&id=<%= p.getId() %>" class="button">Excluir</a>
        </td>
    </tr>
    <%      }
        }
    %>
</table>
</body>
</html>
