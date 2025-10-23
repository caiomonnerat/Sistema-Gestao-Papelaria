package com.sistemamvc.controller;

import com.sistemamvc.dao.PedidoDAO;
import com.sistemamvc.dao.UsuarioDAO;
import com.sistemamvc.model.Pedido;
import com.sistemamvc.model.Usuario;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class PedidoServlet extends HttpServlet {

    private PedidoDAO pedidoDAO = new PedidoDAO();
    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) action = "list";

        try {
            switch (action) {
                case "new":
                    req.setAttribute("usuarios", usuarioDAO.findAll());
                    req.getRequestDispatcher("view/pedido-form.jsp").forward(req, resp);
                    break;
                case "edit":
                    int idEdit = Integer.parseInt(req.getParameter("id"));
                    req.setAttribute("pedido", pedidoDAO.findById(idEdit));
                    req.setAttribute("usuarios", usuarioDAO.findAll());
                    req.getRequestDispatcher("view/pedido-form.jsp").forward(req, resp);
                    break;
                case "delete":
                    int idDelete = Integer.parseInt(req.getParameter("id"));
                    pedidoDAO.delete(idDelete);
                    resp.sendRedirect("pedidos");
                    break;
                default:
                    req.setAttribute("lista", pedidoDAO.findAll());
                    req.getRequestDispatcher("view/pedidos.jsp").forward(req, resp);
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            int id = req.getParameter("id") == null || req.getParameter("id").isEmpty() ? 0 : Integer.parseInt(req.getParameter("id"));
            int usuarioId = Integer.parseInt(req.getParameter("usuario"));
            String status = req.getParameter("status");
            double valorTotal = Double.parseDouble(req.getParameter("valorTotal"));
            String formaPagamento = req.getParameter("formaPagamento");

            String dataStr = req.getParameter("data");
            Date data = new SimpleDateFormat("yyyy-MM-dd").parse(dataStr);

            Usuario usuario = usuarioDAO.findById(usuarioId);
            Pedido pedido = new Pedido(id, usuario, data, status, valorTotal, formaPagamento);

            pedidoDAO.save(pedido);
            resp.sendRedirect("pedidos");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
