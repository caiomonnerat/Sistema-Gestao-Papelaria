<%@ page contentType="text/html;charset=UTF-8" language="java" %> <%@ page
import="com.sistemamvc.model.Fornecedor" %>
<html>
  <head>
    <title>Fornecedor</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/CSS/style.css" />
  </head>
  <body>
    <% Fornecedor f = (Fornecedor) request.getAttribute("fornecedor"); String
    titulo = f != null ? "Editar Fornecedor" : "Novo Fornecedor"; %>
    <h1><%= titulo %></h1>
    <form action="<%=request.getContextPath()%>/fornecedores" method="post">
      <input type="hidden" name="id" value="<%= f != null ? f.getId() : 0 %>" />
      <label>Nome:</label>
      <input type="text" name="nome" value="<%= f != null ? f.getNome() : "" %>"
      required />
      <label>CNPJ:</label>
      <input type="text" name="cnpj" value="<%= f != null ? f.getCnpj() : "" %>"
      required />
      <label>Telefone:</label>
      <input type="text" name="telefone" value="<%= f != null ? f.getTelefone()
      : "" %>" required />
      <label>Endereço:</label>
      <input type="text" name="endereco" value="<%= f != null ? f.getEndereco()
      : "" %>" required />
      <button type="submit" class="button">Salvar</button>
    </form>
    <a href="<%=request.getContextPath()%>/fornecedores?action=list">Voltar</a>
  </body>
</html>
