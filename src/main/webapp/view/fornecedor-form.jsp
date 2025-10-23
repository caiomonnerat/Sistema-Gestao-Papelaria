<%@ page contentType="text/html;charset=UTF-8" language="java" %> <%@ page
import="com.sistemamvc.model.Fornecedor" %>
<html>
  <head>
    <title>Fornecedor</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/CSS/style.css" />
  </head>
  <body>
    <h1>
      <%= request.getAttribute("fornecedor") != null ? "Editar Fornecedor" :
      "Novo Fornecedor" %>
    </h1>
    <form action="fornecedores" method="post">
      <% Fornecedor f = (Fornecedor) request.getAttribute("fornecedor"); %>
      <input type="hidden" name="id" value="<%= f != null ? f.getId() : "" %>"/>
      <label>Nome:</label>
      <input type="text" name="nome" value="<%= f != null ? f.getNome() : "" %>"
      required/>
      <label>CNPJ:</label>
      <input type="text" name="cnpj" value="<%= f != null ? f.getCnpj() : "" %>"
      required/>
      <label>Telefone:</label>
      <input type="text" name="telefone" value="<%= f != null ? f.getTelefone()
      : "" %>" required/>
      <label>Endereço:</label>
      <input type="text" name="endereco" value="<%= f != null ? f.getEndereco()
      : "" %>" required/>
      <button type="submit" class="button">Salvar</button>
    </form>
  </body>
</html>
