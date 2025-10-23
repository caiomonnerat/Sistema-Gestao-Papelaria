package com.sistemamvc.controller;

import com.sistemamvc.dao.FornecedorDAO;
import com.sistemamvc.model.Fornecedor;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class FornecedorServlet extends HttpServlet {

    private FornecedorDAO dao = new FornecedorDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) action = "list";

        try {
            switch (action) {
                case "new":
                    req.getRequestDispatcher("view/fornecedor-form.jsp").forward(req, resp);
                    break;
                case "edit":
                    int idEdit = Integer.parseInt(req.getParameter("id"));
                    req.setAttribute("fornecedor", dao.findById(idEdit));
                    req.getRequestDispatcher("view/fornecedor-form.jsp").forward(req, resp);
                    break;
                case "delete":
                    int idDelete = Integer.parseInt(req.getParameter("id"));
                    dao.delete(idDelete);
                    resp.sendRedirect("fornecedores");
                    break;
                default:
                    req.setAttribute("lista", dao.findAll());
                    req.getRequestDispatcher("view/fornecedores.jsp").forward(req, resp);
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
            String cnpj = req.getParameter("cnpj");
            String telefone = req.getParameter("telefone");
            String endereco = req.getParameter("endereco");

            Fornecedor fornecedor = new Fornecedor(id, nome, cnpj, telefone, endereco);
            dao.save(fornecedor);
            resp.sendRedirect("fornecedores");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}

