package com.sistemamvc.controller;

import com.sistemamvc.dao.ProdutoDAO;
import com.sistemamvc.dao.PedidoDAO;
import com.sistemamvc.dao.UsuarioDAO;
import com.sistemamvc.model.Categoria;
import com.sistemamvc.model.Produto;
import com.sistemamvc.model.Usuario;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public class RelatorioServlet extends HttpServlet {

    private ProdutoDAO produtoDAO = new ProdutoDAO();
    private PedidoDAO pedidoDAO = new PedidoDAO();
    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String tipo = req.getParameter("tipo");

        try {
            switch (tipo) {
                case "produtos-estoque":
                    List<Produto> produtos = produtoDAO.findAll();
                    req.setAttribute("lista", produtos);
                    req.getRequestDispatcher("view/relatorio-produtos-estoque.jsp").forward(req, resp);
                    break;

                case "valor-pedidos":
                    double total = pedidoDAO.valorTotalPedidos();
                    req.setAttribute("totalPedidos", total);
                    req.getRequestDispatcher("view/relatorio-valor-pedidos.jsp").forward(req, resp);
                    break;

                case "clientes":
                    List<Usuario> usuarios = usuarioDAO.findAll();
                    req.setAttribute("lista", usuarios);
                    req.getRequestDispatcher("view/relatorio-clientes.jsp").forward(req, resp);
                    break;

                case "produtos-por-categoria":
                    Map<Categoria, List<Produto>> map = produtoDAO.produtosPorCategoria();
                    req.setAttribute("map", map);
                    req.getRequestDispatcher("view/relatorio-produtos-categoria.jsp").forward(req, resp);
                    break;

                default:
                    resp.getWriter().write("Tipo de relatório inválido");
                    break;
            }
        } catch (Exception e) {
            throw new ServletException("Erro ao gerar relatório", e);
        }
    }
}

