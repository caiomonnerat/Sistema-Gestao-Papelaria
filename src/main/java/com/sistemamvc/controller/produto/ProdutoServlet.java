package com.sistemamvc.controller.produto;

import com.sistemamvc.dao.ProdutoDAO;
import com.sistemamvc.dao.CategoriaDAO;
import com.sistemamvc.dao.FornecedorDAO;
import com.sistemamvc.model.Produto;
import com.sistemamvc.model.Categoria;
import com.sistemamvc.model.Fornecedor;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class ProdutoServlet extends HttpServlet {

    private ProdutoDAO produtoDAO = new ProdutoDAO();
    private CategoriaDAO categoriaDAO = new CategoriaDAO();
    private FornecedorDAO fornecedorDAO = new FornecedorDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) action = "list";

        try {
            switch (action) {
                case "new":
                    req.setAttribute("categorias", categoriaDAO.listarTodos());
                    req.setAttribute("fornecedores", fornecedorDAO.listarTodos());
                    req.getRequestDispatcher("/view/produto/form.jsp").forward(req, resp);
                    break;

                case "edit":
                    int idEdit = Integer.parseInt(req.getParameter("id"));
                    Produto produto = produtoDAO.buscarPorId(idEdit);
                    req.setAttribute("produto", produto);
                    req.setAttribute("categorias", categoriaDAO.listarTodos());
                    req.setAttribute("fornecedores", fornecedorDAO.listarTodos());
                    req.getRequestDispatcher("/view/produto/form.jsp").forward(req, resp);
                    break;

                case "delete":
                    int idDelete = Integer.parseInt(req.getParameter("id"));
                    produtoDAO.excluir(idDelete);
                    resp.sendRedirect(req.getContextPath() + "/produtos?action=list");
                    break;

                default:
                    req.setAttribute("lista", produtoDAO.listarTodos());
                    req.getRequestDispatcher("/view/produto/lista.jsp").forward(req, resp);
            }
        } catch (Exception e) {
            throw new ServletException("Erro ao processar produto", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            int id = req.getParameter("id") == null || req.getParameter("id").isEmpty() ? 0
                    : Integer.parseInt(req.getParameter("id"));
            String nome = req.getParameter("nome");
            double preco = Double.parseDouble(req.getParameter("preco"));
            int quantidade = Integer.parseInt(req.getParameter("quantidade"));
            String marca = req.getParameter("marca");
            String tipo = req.getParameter("tipo");
            int categoriaId = Integer.parseInt(req.getParameter("categoria"));
            int fornecedorId = Integer.parseInt(req.getParameter("fornecedor"));

            Categoria categoria = categoriaDAO.buscarPorId(categoriaId);
            Fornecedor fornecedor = fornecedorDAO.buscarPorId(fornecedorId);

            Produto produto = new Produto(id, nome, preco, quantidade, marca, tipo, categoria, fornecedor);

            if (id == 0) produtoDAO.salvar(produto);
            else produtoDAO.atualizar(produto);

            resp.sendRedirect(req.getContextPath() + "/produtos?action=list");
        } catch (Exception e) {
            throw new ServletException("Erro ao salvar produto", e);
        }
    }
}
