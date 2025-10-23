<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.sistemamvc.model.Fornecedor" %>
<%@ page import="java.util.List" %>
<html>
<head>
    <title>Fornecedores</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/CSS/style.css">
</head>
<body>
<h1>Fornecedores</h1>
<a href="<%=request.getContextPath()%>/fornecedores?action=new" class="button">Novo Fornecedor</a>
<a href="<%=request.getContextPath()%>/index.jsp" class="button">Voltar ao Menu</a>
<table>
    <tr>
        <th>ID</th>
        <th>Nome</th>
        <th>CNPJ</th>
        <th>Telefone</th>
        <th>Endereço</th>
        <th>Ações</th>
    </tr>
<%
    List<Fornecedor> lista = (List<Fornecedor>) request.getAttribute("lista");
    if (lista != null) {
        for (Fornecedor f : lista) {
%>
    <tr>
        <td><%= f.getId() %></td>
        <td><%= f.getNome() %></td>
        <td><%= f.getCnpj() %></td>
        <td><%= f.getTelefone() %></td>
        <td><%= f.getEndereco() %></td>
        <td>
            <a href="<%=request.getContextPath()%>/fornecedores?action=edit&id=<%= f.getId() %>" class="button">Editar</a>
            <a href="<%=request.getContextPath()%>/fornecedores?action=delete&id=<%= f.getId() %>" class="button">Excluir</a>
        </td>
    </tr>
<%      }
    }
%>
</table>
</body>
</html>
