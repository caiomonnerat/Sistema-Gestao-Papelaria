<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.sistemamvc.model.Pedido, com.sistemamvc.model.Usuario" %>
<%@ page import="java.util.List" %>
<html>
<head>
    <title><%= (request.getAttribute("pedido") != null) ? "Editar Pedido" : "Novo Pedido" %></title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/CSS/style.css" />
</head>
<body>
<%
    Pedido pedido = (Pedido) request.getAttribute("pedido");
    List<Usuario> usuarios = (List<Usuario>) request.getAttribute("usuarios");
    boolean isEdit = pedido != null && pedido.getId() != 0;
%>

<h1><%= isEdit ? "Editar Pedido" : "Novo Pedido" %></h1>

<form action="<%=request.getContextPath()%>/pedidos" method="post">
    <input type="hidden" name="id" value="<%= pedido != null ? pedido.getId() : 0 %>" />

    <label>Usuário:</label>
    <select name="usuarioId" required>
        <option value="">Selecione...</option>
        <% for (Usuario u : usuarios) { %>
            <option value="<%= u.getId() %>"
                <%= (isEdit && pedido.getUsuario() != null && pedido.getUsuario().getId() == u.getId()) ? "selected" : "" %>>
                <%= u.getNome() %>
            </option>
        <% } %>
    </select>

    <label>Data:</label>
    <input type="date" name="data"
           value="<%= isEdit && pedido.getData() != null ? new java.text.SimpleDateFormat("yyyy-MM-dd").format(pedido.getData()) : "" %>"
           required />

    <label>Status:</label>
    <input type="text" name="status" value="<%= isEdit ? pedido.getStatus() : "" %>" required />

    <label>Forma de Pagamento:</label>
    <input type="text" name="formaPagamento" value="<%= isEdit ? pedido.getFormaPagamento() : "" %>" required />

    <% if (isEdit) { %>
        <button type="submit">Salvar</button>
    <% } else { %>
        <button type="submit">Avançar para Itens</button>
    <% } %>
</form>

<a href="<%=request.getContextPath()%>/pedidos" class="button">Voltar</a>
</body>
</html>
