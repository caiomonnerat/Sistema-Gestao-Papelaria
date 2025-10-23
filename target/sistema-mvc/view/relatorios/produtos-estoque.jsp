<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.sistemamvc.model.Produto" %>
<%@ page import="java.util.List" %>
<html>
<head>
    <title>Relatório Produtos em Estoque</title>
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
        <h1>Produtos em Estoque</h1>
        <a href="<%=request.getContextPath()%>/index.jsp" class="button">Voltar ao Menu</a>
    </div>
    <table>
        <tr>
            <th>ID</th>
            <th>Nome</th>
            <th>Quantidade</th>
            <th>Categoria</th>
            <th>Fornecedor</th>
        </tr>
        <%
            List<Produto> lista = (List<Produto>) request.getAttribute("lista");
            if (lista != null) {
                for (Produto p : lista) {
        %>
        <tr>
            <td><%= p.getId() %></td>
            <td><%= p.getNome() %></td>
            <td><%= p.getQuantidade() %></td>
            <td><%= p.getCategoria() != null ? p.getCategoria().getNome() : "" %></td>
            <td><%= p.getFornecedor() != null ? p.getFornecedor().getNome() : "" %></td>
        </tr>
        <%      }
            }
        %>
    </table>
</body>
</html>
