<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.sistemamvc.model.ItemPedido, com.sistemamvc.model.Pedido" %>
<%@ page import="java.util.List" %>
<html>
<head>
    <title>Itens do Pedido</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/CSS/style.css">
</head>
<body>

<%
    Pedido pedido = (Pedido) request.getAttribute("pedido");
    if (pedido == null) {
        response.sendRedirect(request.getContextPath() + "/pedidos");
        return;
    }

    List<ItemPedido> lista = (List<ItemPedido>) request.getAttribute("lista");
%>

<h1>Itens do Pedido #<%= pedido.getId() %></h1>

<a href="<%=request.getContextPath()%>/itensPedido?action=new&pedidoId=<%= pedido.getId() %>" class="button">Novo Item</a>
<a href="<%=request.getContextPath()%>/pedidos" class="button">Voltar aos Pedidos</a>

<table>
    <tr>
        <th>ID</th>
        <th>Produto</th>
        <th>Quantidade</th>
        <th>Preço unitário</th>
        <th>Subtotal</th>
        <th>Ações</th>
    </tr>

<%
    if (lista != null && !lista.isEmpty()) {
        for (ItemPedido item : lista) {
%>
    <tr>
        <td><%= item.getId() %></td>
        <td><%= (item.getProduto() != null && item.getProduto().getNome() != null) ? item.getProduto().getNome() : "Produto não carregado" %></td>
        <td><%= item.getQuantidade() %></td>
        <td><%= item.getPreco() %></td>
        <td><%= item.getSubtotal() %></td>
        <td>
            <a href="<%=request.getContextPath()%>/itensPedido?action=edit&id=<%= item.getId() %>&pedidoId=<%= pedido.getId() %>" class="button">Editar</a>
            <a href="<%=request.getContextPath()%>/itensPedido?action=delete&id=<%= item.getId() %>&pedidoId=<%= pedido.getId() %>" class="button">Excluir</a>
        </td>
    </tr>
<%
        }
    } else {
%>
    <tr>
        <td colspan="6">Nenhum item encontrado para este pedido.</td>
    </tr>
<%
    }
%>
</table>

</body>
</html>
