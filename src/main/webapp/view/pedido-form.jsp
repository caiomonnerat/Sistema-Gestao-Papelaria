<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.sistemamvc.model.Pedido, com.sistemamvc.model.Usuario" %>
<%@ page import="java.util.List" %>
<html>
<head>
    <title>Pedido</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/CSS/style.css" />
</head>
<body>
<%
    String titulo = request.getAttribute("pedido") != null ? "Editar Pedido" : "Novo Pedido";
    Pedido pedido = (Pedido) request.getAttribute("pedido");
    List<Usuario> usuarios = (List<Usuario>) request.getAttribute("usuarios");
%>
<h1><%= titulo %></h1>
<form action="pedidos" method="post">
    <input type="hidden" name="id" value="<%= pedido != null ? pedido.getId() : 0 %>" />
    <label>Usuário:</label>
    <select name="usuario">
        <% for(Usuario u : usuarios) { %>
            <option value="<%= u.getId() %>" <%= pedido != null && pedido.getUsuario().getId() == u.getId() ? "selected" : "" %>><%= u.getNome() %></option>
        <% } %>
    </select>
    <label>Data:</label>
    <input type="date" name="data" value="<%= pedido != null ? pedido.getData().toString() : "" %>" required />
    <label>Status:</label>
    <input type="text" name="status" value="<%= pedido != null ? pedido.getStatus() : "" %>" />
    <label>Valor Total:</label>
    <input type="number" step="0.01" name="valorTotal" value="<%= pedido != null ? pedido.getValorTotal() : 0 %>" />
    <label>Forma de Pagamento:</label>
    <input type="text" name="formaPagamento" value="<%= pedido != null ? pedido.getFormaPagamento() : "" %>" />
    <button type="submit">Salvar</button>
</form>
<a href="pedidos">Voltar</a>
</body>
</html>

