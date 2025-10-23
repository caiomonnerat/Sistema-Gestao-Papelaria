<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.sistemamvc.model.ItemPedido" %>
<%@ page import="com.sistemamvc.model.Pedido" %>
<%@ page import="com.sistemamvc.model.Produto" %>
<%@ page import="java.util.List" %>
<html>
<head>
    <title>Item do Pedido</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/CSS/style.css">
</head>
<body>
<%
    Pedido pedido = (Pedido) request.getAttribute("pedido");
    ItemPedido item = (ItemPedido) request.getAttribute("item");
    List<Produto> produtos = (List<Produto>) request.getAttribute("produtos");
    String titulo = (item != null) ? "Editar Item do Pedido" : "Novo Item do Pedido";
%>

<h1><%= titulo %> - Pedido #<%= pedido != null ? pedido.getId() : "" %></h1>

<form action="itenspedido" method="post">
    <input type="hidden" name="id" value="<%= item != null ? item.getId() : 0 %>"/>
    <input type="hidden" name="pedidoId" value="<%= pedido != null ? pedido.getId() : 0 %>"/>

    <label>Produto:</label>
    <select name="produtoId" required>
        <option value="">Selecione...</option>
        <% if (produtos != null) {
               for (Produto p : produtos) { %>
            <option value="<%= p.getId() %>"
                <%= (item != null && item.getProduto().getId() == p.getId()) ? "selected" : "" %>>
                <%= p.getNome() %>
            </option>
        <%   }
           } %>
    </select>

    <label>Quantidade:</label>
    <input type="number" name="quantidade" value="<%= item != null ? item.getQuantidade() : 1 %>" required/>

    <label>Preço unitário:</label>
    <input type="number" step="0.01" name="preco" 
           value="<%= item != null ? item.getPreco() : (produtos != null && !produtos.isEmpty() ? produtos.get(0).getPreco() : 0.0) %>" required/>

    <button type="submit">Salvar</button>
</form>

<a href="itenspedido?pedidoId=<%= pedido != null ? pedido.getId() : 0 %>" class="button">Voltar</a>

</body>
</html>
