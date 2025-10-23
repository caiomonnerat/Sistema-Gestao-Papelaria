<%@ page contentType="text/html;charset=UTF-8" language="java" %> <%@ page
import="com.sistemamvc.model.Categoria" %>
<html>
  <head>
    <title>Categoria</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/CSS/style.css" />
  </head>
  <body>
    <% Categoria categoria = (Categoria) request.getAttribute("categoria");
    String titulo = categoria != null ? "Editar Categoria" : "Nova Categoria";
    %>
    <h1><%= titulo %></h1>
    <form action="<%=request.getContextPath()%>/categorias" method="post">
      <input
        type="hidden"
        name="id"
        value="<%= categoria != null ? categoria.getId() : 0 %>"
      />
      <label>Nome:</label>
      <input type="text" name="nome" value="<%= categoria != null ?
      categoria.getNome() : "" %>" required />
      <label>Descrição:</label>
      <input type="text" name="descricao" value="<%= categoria != null ?
      categoria.getDescricao() : "" %>" />
      <button type="submit">Salvar</button>
    </form>
    <a href="<%=request.getContextPath()%>/categorias?action=list">Voltar</a>
  </body>
</html>
