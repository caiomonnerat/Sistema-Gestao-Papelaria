<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
  <head>
    <title>Relatório Valor Total de Pedidos</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/CSS/style.css" />
    <style>
      .header-relatorio {
        display: flex;
        justify-content: space-between;
        align-items: center;
        margin-bottom: 20px;
      }
    </style>
  </head>
  <body>
    <div class="header-relatorio">
      <h1>Valor Total de Pedidos</h1>
      <a href="<%=request.getContextPath()%>/index.jsp" class="button"
        >Voltar ao Menu</a
      >
    </div>
    <p>
      <strong>Total:</strong> R$ <%= request.getAttribute("totalPedidos") %>
    </p>
  </body>
</html>
