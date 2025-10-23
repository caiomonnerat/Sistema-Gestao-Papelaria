package com.sistemamvc.controller;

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
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) action = "list";

        try {
            switch (action) {
                case "new":
                    req.setAttribute("categorias", categoriaDAO.findAll());
                    req.setAttribute("fornecedores", fornecedorDAO.findAll());
                    req.getRequestDispatcher("view/produto-form.jsp").forward(req, resp);
                    break;
                case "edit":
                    int idEdit = Integer.parseInt(req.getParameter("id"));
                    Produto produto = produtoDAO.findById(idEdit);
                    req.setAttribute("produto", produto);
                    req.setAttribute("categorias", categoriaDAO.findAll());
                    req.setAttribute("fornecedores", fornecedorDAO.findAll());
                    req.getRequestDispatcher("view/produto-form.jsp").forward(req, resp);
                    break;
                case "delete":
                    int idDelete = Integer.parseInt(req.getParameter("id"));
                    produtoDAO.delete(idDelete);
                    resp.sendRedirect("produtos");
                    break;
                default:
                    req.setAttribute("lista", produtoDAO.findAll());
                    req.getRequestDispatcher("view/produtos.jsp").forward(req, resp);
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            int id = req.getParameter("id") == null || req.getParameter("id").isEmpty() ? 0 : Integer.parseInt(req.getParameter("id"));
            String nome = req.getParameter("nome");
            double preco = Double.parseDouble(req.getParameter("preco"));
            int quantidade = Integer.parseInt(req.getParameter("quantidade"));
            String marca = req.getParameter("marca");
            String tipo = req.getParameter("tipo");
            int categoriaId = Integer.parseInt(req.getParameter("categoria"));
            int fornecedorId = Integer.parseInt(req.getParameter("fornecedor"));

            Categoria categoria = categoriaDAO.findById(categoriaId);
            Fornecedor fornecedor = fornecedorDAO.findById(fornecedorId);

            Produto produto = new Produto(id, nome, preco, quantidade, marca, tipo, categoria, fornecedor);
            produtoDAO.save(produto);
            resp.sendRedirect("produtos");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
