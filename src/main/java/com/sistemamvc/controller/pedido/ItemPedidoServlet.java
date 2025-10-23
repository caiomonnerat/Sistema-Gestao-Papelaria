package com.sistemamvc.controller.pedido;

import com.sistemamvc.dao.ItemPedidoDAO;
import com.sistemamvc.dao.PedidoDAO;
import com.sistemamvc.dao.ProdutoDAO;
import com.sistemamvc.model.ItemPedido;
import com.sistemamvc.model.Pedido;
import com.sistemamvc.model.Produto;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class ItemPedidoServlet extends HttpServlet {

    private ItemPedidoDAO itemDAO;
    private PedidoDAO pedidoDAO;
    private ProdutoDAO produtoDAO;

    @Override
    public void init() {
        itemDAO = new ItemPedidoDAO();
        pedidoDAO = new PedidoDAO();
        produtoDAO = new ProdutoDAO();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        if (action == null) action = "list";

        String pedidoIdParam = req.getParameter("pedidoId");
        if (pedidoIdParam == null || pedidoIdParam.isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/pedidos");
            return;
        }

        int pedidoId = Integer.parseInt(pedidoIdParam);
        Pedido pedido = pedidoDAO.buscarPorId(pedidoId);
        if (pedido == null) {
            resp.sendRedirect(req.getContextPath() + "/pedidos");
            return;
        }

        req.setAttribute("pedido", pedido);

        switch (action) {
            case "new":
                req.setAttribute("produtos", produtoDAO.listarTodos());
                req.getRequestDispatcher("/view/itempedido/form.jsp").forward(req, resp);
                break;

            case "edit":
                String idParam = req.getParameter("id");
                if (idParam == null || idParam.isEmpty()) {
                    resp.sendRedirect(req.getContextPath() + "/itensPedido?pedidoId=" + pedidoId);
                    return;
                }
                int idEdit = Integer.parseInt(idParam);
                ItemPedido itemEdit = itemDAO.buscarPorId(idEdit);
                if (itemEdit == null) {
                    resp.sendRedirect(req.getContextPath() + "/itensPedido?pedidoId=" + pedidoId);
                    return;
                }
                req.setAttribute("item", itemEdit);
                req.setAttribute("produtos", produtoDAO.listarTodos());
                req.getRequestDispatcher("/view/itempedido/form.jsp").forward(req, resp);
                break;

            case "delete":
                idParam = req.getParameter("id");
                if (idParam != null && !idParam.isEmpty()) {
                    int idDelete = Integer.parseInt(idParam);
                    ItemPedido itemDel = itemDAO.buscarPorId(idDelete);
                    if (itemDel != null) {
                        Produto produtoDel = itemDel.getProduto();
                        produtoDel.setQuantidade(produtoDel.getQuantidade() + itemDel.getQuantidade());
                        produtoDAO.atualizar(produtoDel);

                        itemDAO.excluir(idDelete);

                        double novoTotal = itemDAO.somarTotalPorPedido(pedidoId);
                        pedido.setValorTotal(novoTotal);
                        pedidoDAO.atualizar(pedido);
                    }
                }
                resp.sendRedirect(req.getContextPath() + "/itensPedido?pedidoId=" + pedidoId);
                break;

            default:
                List<ItemPedido> lista = itemDAO.listarPorPedido(pedidoId);
                req.setAttribute("lista", lista);
                req.getRequestDispatcher("/view/itempedido/lista.jsp").forward(req, resp);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try {
            int id = req.getParameter("id") == null || req.getParameter("id").isEmpty() ? 0
                    : Integer.parseInt(req.getParameter("id"));

            int produtoId = Integer.parseInt(req.getParameter("produtoId"));
            int pedidoId = Integer.parseInt(req.getParameter("pedidoId"));
            int quantidade = Integer.parseInt(req.getParameter("quantidade"));

            Produto produto = produtoDAO.buscarPorId(produtoId);
            Pedido pedido = pedidoDAO.buscarPorId(pedidoId);

            if (produto == null || pedido == null) {
                resp.sendRedirect(req.getContextPath() + "/pedidos");
                return;
            }

            if (id == 0) {
                if (produto.getQuantidade() < quantidade) {
                    throw new ServletException("Estoque insuficiente para este produto!");
                }

                ItemPedido item = new ItemPedido();
                item.setProduto(produto);
                item.setPedido(pedido);
                item.setQuantidade(quantidade);
                item.setPreco(produto.getPreco());
                item.setSubtotal(produto.getPreco() * quantidade);

                itemDAO.salvar(item);

                produto.setQuantidade(produto.getQuantidade() - quantidade);
                produtoDAO.atualizar(produto);

            } else {
                ItemPedido itemExistente = itemDAO.buscarPorId(id);
                if (itemExistente == null) {
                    throw new ServletException("Item não encontrado!");
                }

                Produto produtoAntigo = itemExistente.getProduto();

                if (produtoAntigo.getId() != produto.getId()) {
                    produtoAntigo.setQuantidade(produtoAntigo.getQuantidade() + itemExistente.getQuantidade());
                    produtoDAO.atualizar(produtoAntigo);

                    if (produto.getQuantidade() < quantidade) {
                        throw new ServletException("Estoque insuficiente para este produto!");
                    }

                    produto.setQuantidade(produto.getQuantidade() - quantidade);
                    produtoDAO.atualizar(produto);

                    itemExistente.setProduto(produto);
                } else {
                    int diferenca = quantidade - itemExistente.getQuantidade();
                    if (diferenca > 0 && produto.getQuantidade() < diferenca) {
                        throw new ServletException("Estoque insuficiente para este produto!");
                    }

                    produto.setQuantidade(produto.getQuantidade() - diferenca);
                    produtoDAO.atualizar(produto);
                }

                itemExistente.setQuantidade(quantidade);
                itemExistente.setSubtotal(produto.getPreco() * quantidade);
                itemDAO.atualizar(itemExistente);
            }

            double novoTotal = itemDAO.somarTotalPorPedido(pedidoId);
            pedido.setValorTotal(novoTotal);
            pedidoDAO.atualizar(pedido);

            resp.sendRedirect(req.getContextPath() + "/itensPedido?pedidoId=" + pedidoId);

        } catch (NumberFormatException e) {
            resp.sendRedirect(req.getContextPath() + "/pedidos");
        } catch (ServletException e) {
            req.setAttribute("erro", e.getMessage());
            doGet(req, resp);
        } catch (Exception e) {
            throw new ServletException("Erro ao salvar item do pedido", e);
        }
    }
}
