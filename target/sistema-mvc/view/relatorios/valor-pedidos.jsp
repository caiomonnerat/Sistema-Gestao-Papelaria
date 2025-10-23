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
      .total-pedidos {
        font-size: 1.5em;
        font-weight: bold;
        padding: 15px;
        border: 1px solid #ccc;
        display: inline-block;
        background-color: #f9f9f9;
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
    <div class="total-pedidos">
      Total: R$ <%= String.format("%.2f", request.getAttribute("totalPedidos"))
      %>
    </div>
  </body>
</html>
