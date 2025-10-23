<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
  <head>
    <title>Sistema Papelaria</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/CSS/style.css" />
    <style>
      body {
        background-color: #f5f5f5;
        margin: 0;
        padding: 0;
        font-family: Arial, sans-serif;
      }

      .container {
        max-width: 600px;
        margin: 40px auto;
        padding: 20px;
        background: white;
        border-radius: 8px;
        box-shadow: 0 2px 10px rgba(0, 0, 0, 0.2);
        text-align: center;
      }

      h1 {
        margin-bottom: 20px;
        color: #051a2f;
      }

      nav {
        display: flex;
        flex-direction: column;
        gap: 10px;
      }

      nav a {
        display: block;
        padding: 12px;
        background-color: #082646;
        color: white;
        text-decoration: none;
        border-radius: 6px;
        transition: background-color 0.3s ease;
        font-weight: bold;
      }

      nav a:hover {
        background-color: #051a2f;
      }

      .relatorios-title {
        margin-top: 20px;
        margin-bottom: 5px;
        font-size: 14px;
        font-weight: bold;
        color: #333;
        text-transform: uppercase;
        letter-spacing: 1px;
        border-top: 1px solid #ccc;
        padding-top: 10px;
      }

      .relatorios {
        display: flex;
        flex-direction: column;
        gap: 8px;
      }

      .relatorios a {
        background-color: #4a5d7d;
      }

      .relatorios a:hover {
        background-color: #2c3f60;
      }
    </style>
  </head>
  <body>
    <div class="container">
      <h1>Bem-vindo ao Sistema de Gestão - Papelaria</h1>

      <nav>
        <a href="categorias">Categorias</a>
        <a href="produtos">Produtos</a>
        <a href="usuarios">Usuários</a>
        <a href="pedidos">Pedidos</a>
        <a href="itensPedido">Itens de Pedido</a>
        <a href="fornecedores">Fornecedores</a>

        <div class="relatorios-title">Relatórios</div>
        <div class="relatorios">
          <a href="relatorios?tipo=produtos-estoque">Produtos em Estoque</a>
          <a href="relatorios?tipo=valor-pedidos">Valor Total de Pedidos</a>
          <a href="relatorios?tipo=clientes">Clientes Cadastrados</a>
          <a href="relatorios?tipo=produtos-por-categoria"
            >Produtos por Categoria</a
          >
        </div>
      </nav>
    </div>
  </body>
</html>
