<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.sistemamvc.model.Pedido" %>
<%@ page import="java.util.List" %>
<html>
<head>
    <title>Pedidos</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/CSS/style.css">
</head>
<body>
<h1>Pedidos</h1>
<a href="pedidos?action=new" class="button">Novo Pedido</a>
<a href="<%=request.getContextPath()%>/index.jsp" class="button">Voltar ao Menu</a>
<table>
    <tr>
        <th>ID</th>
        <th>Usuário</th>
        <th>Data</th>
        <th>Status</th>
        <th>Valor Total</th>
        <th>Forma Pagamento</th>
        <th>Ações</th>
    </tr>
    <%
        List<Pedido> lista = (List<Pedido>) request.getAttribute("lista");
        if (lista != null) {
            for (Pedido p : lista) {
    %>
    <tr>
        <td><%= p.getId() %></td>
        <td><%= p.getUsuario() != null ? p.getUsuario().getNome() : "" %></td>
        <td><%= p.getData() %></td>
        <td><%= p.getStatus() %></td>
        <td><%= p.getValorTotal() %></td>
        <td><%= p.getFormaPagamento() %></td>
        <td>
            <a href="pedidos?action=edit&id=<%= p.getId() %>" class="button">Editar</a>
            <a href="pedidos?action=delete&id=<%= p.getId() %>" class="button">Excluir</a>
            <a href="itenspedido?pedidoId=<%= p.getId() %>" class="button">Itens</a>
        </td>
    </tr>
    <%      }
        }
    %>
</table>
</body>
</html>
