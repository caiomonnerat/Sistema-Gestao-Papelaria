<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.sistemamvc.model.Produto, com.sistemamvc.model.Categoria, com.sistemamvc.model.Fornecedor" %>
<%@ page import="java.util.List" %>
<html>
<head>
    <title>Produto</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/CSS/style.css" />
</head>
<body>
<%
    String titulo = request.getAttribute("produto") != null ? "Editar Produto" : "Novo Produto";
    Produto produto = (Produto) request.getAttribute("produto");
    List<Categoria> categorias = (List<Categoria>) request.getAttribute("categorias");
    List<com.sistemamvc.model.Fornecedor> fornecedores = (List<com.sistemamvc.model.Fornecedor>) request.getAttribute("fornecedores");
%>
<h1><%= titulo %></h1>
<form action="produtos" method="post">
    <input type="hidden" name="id" value="<%= produto != null ? produto.getId() : 0 %>" />
    <label>Nome:</label>
    <input type="text" name="nome" value="<%= produto != null ? produto.getNome() : "" %>" required />
    <label>Preço:</label>
    <input type="number" step="0.01" name="preco" value="<%= produto != null ? produto.getPreco() : 0 %>" required />
    <label>Quantidade:</label>
    <input type="number" name="quantidade" value="<%= produto != null ? produto.getQuantidade() : 0 %>" required />
    <label>Marca:</label>
    <input type="text" name="marca" value="<%= produto != null ? produto.getMarca() : "" %>" />
    <label>Tipo:</label>
    <input type="text" name="tipo" value="<%= produto != null ? produto.getTipo() : "" %>" />
    <label>Categoria:</label>
    <select name="categoria">
        <% for(Categoria c : categorias) { %>
            <option value="<%= c.getId() %>" <%= produto != null && produto.getCategoria().getId() == c.getId() ? "selected" : "" %>><%= c.getNome() %></option>
        <% } %>
    </select>
    <label>Fornecedor:</label>
    <select name="fornecedor">
        <option value="0">-- Nenhum --</option>
        <% for(com.sistemamvc.model.Fornecedor f : fornecedores) { %>
            <option value="<%= f.getId() %>" <%= produto != null && produto.getFornecedor() != null && produto.getFornecedor().getId() == f.getId() ? "selected" : "" %>><%= f.getNome() %></option>
        <% } %>
    </select>
    <button type="submit">Salvar</button>
</form>
<a href="produtos">Voltar</a>
</body>
</html>

