package com.sistemamvc.controller;

import com.sistemamvc.dao.CategoriaDAO;
import com.sistemamvc.model.Categoria;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class CategoriaServlet extends HttpServlet {

    private CategoriaDAO dao = new CategoriaDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) action = "list";

        try {
            switch (action) {
                case "new":
                    req.getRequestDispatcher("view/categoria-form.jsp").forward(req, resp);
                    break;
                case "edit":
                    int idEdit = Integer.parseInt(req.getParameter("id"));
                    req.setAttribute("categoria", dao.findById(idEdit));
                    req.getRequestDispatcher("view/categoria-form.jsp").forward(req, resp);
                    break;
                case "delete":
                    int idDelete = Integer.parseInt(req.getParameter("id"));
                    dao.delete(idDelete);
                    resp.sendRedirect("categorias");
                    break;
                default:
                    req.setAttribute("lista", dao.findAll());
                    req.getRequestDispatcher("view/categorias.jsp").forward(req, resp);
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
            String descricao = req.getParameter("descricao");

            Categoria categoria = new Categoria(id, nome, descricao);
            dao.save(categoria);
            resp.sendRedirect("categorias");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}

