<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.sistemamvc.model.ItemPedido" %>
<%@ page import="com.sistemamvc.model.Pedido" %>
<%@ page import="java.util.List" %>
<html>
<head>
    <title>Itens do Pedido</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/CSS/style.css">
</head>
<body>
<%
    Pedido pedido = (Pedido) request.getAttribute("pedido");
    List<ItemPedido> lista = (List<ItemPedido>) request.getAttribute("lista");
%>

<h1>Itens do Pedido #<%= pedido.getId() %></h1>

<a href="itenspedido?action=new&pedidoId=<%= pedido.getId() %>" class="button">Novo Item</a>
<a href="<%=request.getContextPath()%>/pedidos" class="button">Voltar aos Pedidos</a>

<table>
    <tr>
        <th>ID</th>
        <th>Produto</th>
        <th>Quantidade</th>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.sistemamvc.model.ItemPedido" %>
<%@ page import="com.sistemamvc.model.Pedido" %>
<%@ page import="java.util.List" %>
<html>
<head>
    <title>Itens do Pedido</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/CSS/style.css">
</head>
<body>
<%
    Pedido pedido = (Pedido) request.getAttribute("pedido");
    List<ItemPedido> lista = (List<ItemPedido>) request.getAttribute("lista");
%>

<h1>Itens do Pedido #<%= pedido != null ? pedido.getId() : "" %></h1>

<!-- Sempre passa o pedidoId -->
<a href="itenspedido?action=new&pedidoId=<%= pedido != null ? pedido.getId() : 0 %>" class="button">Novo Item</a>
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
        if (lista != null) {
            for (ItemPedido item : lista) {
    %>
    <tr>
        <td><%= item.getId() %></td>
        <td><%= item.getProduto().getNome() %></td>
        <td><%= item.getQuantidade() %></td>
        <td><%= item.getPreco() %></td>
        <td><%= item.getSubtotal() %></td>
        <td>
            <a href="itenspedido?action=edit&id=<%= item.getId() %>&pedidoId=<%= pedido != null ? pedido.getId() : 0 %>" class="button">Editar</a>
            <a href="itenspedido?action=delete&id=<%= item.getId() %>&pedidoId=<%= pedido != null ? pedido.getId() : 0 %>" class="button">Excluir</a>
        </td>
    </tr>
    <%      }
        }
    %>
</table>

</body>
</html>
        <th>Subtotal</th>
        <th>Ações</th>
    </tr>
    <%
        if (lista != null) {
            for (ItemPedido item : lista) {
    %>
    <tr>
        <td><%= item.getId() %></td>
        <td><%= item.getProduto().getNome() %></td>
        <td><%= item.getQuantidade() %></td>
        <td><%= item.getPreco() %></td>
        <td><%= item.getSubtotal() %></td>
        <td>
            <a href="itenspedido?action=edit&id=<%= item.getId() %>&pedidoId=<%= pedido.getId() %>" class="button">Editar</a>
            <a href="itenspedido?action=delete&id=<%= item.getId() %>&pedidoId=<%= pedido.getId() %>" class="button">Excluir</a>
        </td>
    </tr>
    <%      }
        }
    %>
</table>
</body>
</html>
