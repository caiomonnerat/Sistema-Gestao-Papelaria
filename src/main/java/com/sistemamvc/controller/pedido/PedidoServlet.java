package com.sistemamvc.controller.pedido;

import com.sistemamvc.dao.PedidoDAO;
import com.sistemamvc.dao.UsuarioDAO;
import com.sistemamvc.model.ItemPedido;
import com.sistemamvc.model.Pedido;
import com.sistemamvc.model.Usuario;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class PedidoServlet extends HttpServlet {

    private PedidoDAO pedidoDAO;
    private UsuarioDAO usuarioDAO;

    @Override
    public void init() {
        pedidoDAO = new PedidoDAO();
        usuarioDAO = new UsuarioDAO();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        if (action == null) action = "list";

        try {
            switch (action) {
                case "new":
                    req.setAttribute("usuarios", usuarioDAO.listarTodos());
                    req.getRequestDispatcher("/view/pedido/form.jsp").forward(req, resp);
                    break;

                case "edit":
                    int idEdit = Integer.parseInt(req.getParameter("id"));
                    Pedido pedidoEdit = pedidoDAO.buscarPorId(idEdit);
                    req.setAttribute("pedido", pedidoEdit);
                    req.setAttribute("usuarios", usuarioDAO.listarTodos());
                    req.getRequestDispatcher("/view/pedido/form.jsp").forward(req, resp);
                    break;

                case "delete":
                    int idDelete = Integer.parseInt(req.getParameter("id"));
                    pedidoDAO.excluir(idDelete);
                    resp.sendRedirect(req.getContextPath() + "/pedidos?action=list");
                    break;

                default:
                    List<Pedido> lista = pedidoDAO.listarTodos();
                    req.setAttribute("lista", lista);
                    req.getRequestDispatcher("/view/pedido/lista.jsp").forward(req, resp);
                    break;
            }
        } catch (Exception e) {
            throw new ServletException("Erro ao processar pedido", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try {
            int id = req.getParameter("id") == null || req.getParameter("id").isEmpty() ? 0
                    : Integer.parseInt(req.getParameter("id"));

            int usuarioId = Integer.parseInt(req.getParameter("usuarioId"));
            Usuario usuario = usuarioDAO.buscarPorId(usuarioId);

            String dataStr = req.getParameter("data");
            Date data = new SimpleDateFormat("yyyy-MM-dd").parse(dataStr);

            String status = req.getParameter("status");
            String formaPagamento = req.getParameter("formaPagamento");

            Pedido pedido;

            if (id == 0) {
                pedido = new Pedido();
                pedido.setUsuario(usuario);
                pedido.setData(data);
                pedido.setStatus(status);
                pedido.setFormaPagamento(formaPagamento);
                pedido.setValorTotal(0.0);

                Pedido novoPedido = pedidoDAO.salvar(pedido);

                resp.sendRedirect(req.getContextPath() + "/itensPedido?pedidoId=" + novoPedido.getId());

            } else {
                pedido = pedidoDAO.buscarPorId(id);
                pedido.setUsuario(usuario);
                pedido.setData(data);
                pedido.setStatus(status);
                pedido.setFormaPagamento(formaPagamento);

                double total = 0.0;
                if (pedido.getItens() != null) {
                    for (ItemPedido item : pedido.getItens()) {
                        total += item.getSubtotal();
                    }
                }
                pedido.setValorTotal(total);

                pedidoDAO.atualizar(pedido);

                resp.sendRedirect(req.getContextPath() + "/pedidos?action=list");
            }

        } catch (Exception e) {
            throw new ServletException("Erro ao salvar pedido", e);
        }
    }
}
