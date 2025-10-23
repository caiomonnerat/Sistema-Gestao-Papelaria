package com.sistemamvc.controller;

import com.sistemamvc.dao.ItemPedidoDAO;
import com.sistemamvc.dao.ProdutoDAO;
import com.sistemamvc.dao.PedidoDAO;
import com.sistemamvc.model.ItemPedido;
import com.sistemamvc.model.Produto;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet("/itenspedido")
public class ItemPedidoServlet extends HttpServlet {

    private ItemPedidoDAO itemDAO = new ItemPedidoDAO();
    private ProdutoDAO produtoDAO = new ProdutoDAO();
    private PedidoDAO pedidoDAO = new PedidoDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) action = "list";

        String pedidoIdParam = req.getParameter("pedidoId");
        int pedidoId = 0;

        if (pedidoIdParam != null && !pedidoIdParam.isEmpty()) {
            pedidoId = Integer.parseInt(pedidoIdParam);
        } else {
            resp.sendRedirect(req.getContextPath() + "/pedidos");
            return;
        }

        try {
            switch (action) {
                case "new":
                    req.setAttribute("pedido", pedidoDAO.findById(pedidoId));
                    req.setAttribute("produtos", produtoDAO.findAll());
                    req.getRequestDispatcher("view/itempedido-form.jsp").forward(req, resp);
                    break;

                case "edit":
                    String idEditParam = req.getParameter("id");
                    final int idEdit = (idEditParam != null && !idEditParam.isEmpty()) ? Integer.parseInt(idEditParam) : 0;

                    ItemPedido itemEdit = itemDAO.findAllByPedido(pedidoId)
                            .stream()
                            .filter(i -> i.getId() == idEdit)
                            .findFirst()
                            .orElse(null);

                    req.setAttribute("item", itemEdit);
                    req.setAttribute("pedido", pedidoDAO.findById(pedidoId));
                    req.setAttribute("produtos", produtoDAO.findAll());
                    req.getRequestDispatcher("view/itempedido-form.jsp").forward(req, resp);
                    break;

                case "delete":
                    String idDeleteParam = req.getParameter("id");
                    int idDelete = (idDeleteParam != null && !idDeleteParam.isEmpty()) ? Integer.parseInt(idDeleteParam) : 0;

                    itemDAO.delete(idDelete);
                    resp.sendRedirect("itenspedido?pedidoId=" + pedidoId);
                    break;

                default:
                    req.setAttribute("lista", itemDAO.findAllByPedido(pedidoId));
                    req.setAttribute("pedido", pedidoDAO.findById(pedidoId));
                    req.getRequestDispatcher("view/itenspedido.jsp").forward(req, resp);
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            String pedidoIdParam = req.getParameter("pedidoId");
            int pedidoId = (pedidoIdParam != null && !pedidoIdParam.isEmpty()) ? Integer.parseInt(pedidoIdParam) : 0;

            if (pedidoId == 0) {
                resp.sendRedirect(req.getContextPath() + "/pedidos");
                return;
            }

            String idParam = req.getParameter("id");
            int id = (idParam == null || idParam.isEmpty()) ? 0 : Integer.parseInt(idParam);

            String produtoParam = req.getParameter("produtoId");
            int produtoId = (produtoParam != null && !produtoParam.isEmpty()) ? Integer.parseInt(produtoParam) : 0;

            String quantidadeParam = req.getParameter("quantidade");
            int quantidade = (quantidadeParam != null && !quantidadeParam.isEmpty()) ? Integer.parseInt(quantidadeParam) : 1;

            Produto produto = produtoDAO.findById(produtoId);

            ItemPedido item = new ItemPedido(id, produto, quantidade);

            itemDAO.save(pedidoId, item);
            resp.sendRedirect("itenspedido?pedidoId=" + pedidoId);

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
