package com.sistemamvc.controller.relatorios;

import com.sistemamvc.dao.ProdutoDAO;
import com.sistemamvc.dao.PedidoDAO;
import com.sistemamvc.dao.UsuarioDAO;
import com.sistemamvc.model.Categoria;
import com.sistemamvc.model.Perfil;
import com.sistemamvc.model.Produto;
import com.sistemamvc.model.Usuario;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;
import java.util.Map;

@WebServlet("/relatorios")
public class RelatorioServlet extends HttpServlet {

    private ProdutoDAO produtoDAO = new ProdutoDAO();
    private PedidoDAO pedidoDAO = new PedidoDAO();
    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String tipo = req.getParameter("tipo");

        try {
            if (tipo == null) {
                resp.getWriter().write("Parâmetro 'tipo' não informado");
                return;
            }

            switch (tipo) {
                case "produtos-estoque":
                    List<Produto> produtos = produtoDAO.listarTodos();
                    req.setAttribute("lista", produtos);
                    req.getRequestDispatcher("/view/relatorios/produtos-estoque.jsp").forward(req, resp);
                    break;

                case "valor-pedidos":
                    double total = pedidoDAO.valorTotalPedidos();
                    req.setAttribute("totalPedidos", total);
                    req.getRequestDispatcher("/view/relatorios/valor-pedidos.jsp").forward(req, resp);
                    break;

                case "clientes":
                    List<Usuario> clientes = usuarioDAO.listarPorPerfil(Perfil.CLIENTE);
                    req.setAttribute("lista", clientes);
                    req.getRequestDispatcher("/view/relatorios/clientes.jsp").forward(req, resp);
                    break;

                case "produtos-por-categoria":
                    Map<Categoria, List<Produto>> map = produtoDAO.produtosPorCategoria();
                    req.setAttribute("map", map);
                    req.getRequestDispatcher("/view/relatorios/produtos-categoria.jsp").forward(req, resp);
                    break;

                default:
                    resp.getWriter().write("Tipo de relatório inválido: " + tipo);
                    break;
            }

        } catch (Exception e) {
            throw new ServletException("Erro ao gerar relatório", e);
        }
    }
}
