<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.sistemamvc.model.Produto" %>
<%@ page import="com.sistemamvc.model.Categoria" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Map" %>
<html>
<head>
    <title>Relatório Produtos por Categoria</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/CSS/style.css">
    <style>
        .header-relatorio {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 20px;
        }
    </style>
</head>
<body>
    <div class="header-relatorio">
        <h1>Produtos por Categoria</h1>
        <a href="<%=request.getContextPath()%>/index.jsp" class="button">Voltar ao Menu</a>
    </div>
    <%
        Map<Categoria, List<Produto>> map = (Map<Categoria, List<Produto>>) request.getAttribute("map");
        if (map != null) {
            for (Categoria c : map.keySet()) {
    %>
    <h2><%= c.getNome() %></h2>
    <table>
        <tr>
            <th>ID</th>
            <th>Nome</th>
            <th>Preço</th>
            <th>Quantidade</th>
            <th>Marca</th>
            <th>Tipo</th>
        </tr>
        <%
            for (Produto p : map.get(c)) {
        %>
        <tr>
            <td><%= p.getId() %></td>
            <td><%= p.getNome() %></td>
            <td><%= p.getPreco() %></td>
            <td><%= p.getQuantidade() %></td>
            <td><%= p.getMarca() %></td>
            <td><%= p.getTipo() %></td>
        </tr>
        <% } %>
    </table>
    <%  } } %>
</body>
</html>
