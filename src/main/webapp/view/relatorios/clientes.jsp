<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.sistemamvc.model.Usuario" %>
<%@ page import="java.util.List" %>
<html>
<head>
    <title>Relatório Clientes Cadastrados</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/CSS/style.css">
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
        <h1>Clientes Cadastrados</h1>
        <a href="<%=request.getContextPath()%>/index.jsp" class="button">Voltar ao Menu</a>
    </div>
    <table>
        <tr>
            <th>ID</th>
            <th>Nome</th>
            <th>Email</th>
            <th>Perfil</th>
        </tr>
        <%
            List<Usuario> lista = (List<Usuario>) request.getAttribute("lista");
            if (lista != null) {
                for (Usuario u : lista) {
        %>
        <tr>
            <td><%= u.getId() %></td>
            <td><%= u.getNome() %></td>
            <td><%= u.getEmail() %></td>
            <td><%= u.getPerfil() != null ? u.getPerfil().name() : "" %></td>
        </tr>
        <%      }
            }
        %>
    </table>
</body>
</html>
