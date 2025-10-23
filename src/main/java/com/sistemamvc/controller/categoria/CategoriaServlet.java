package com.sistemamvc.controller.categoria;

import com.sistemamvc.dao.CategoriaDAO;
import com.sistemamvc.model.Categoria;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class CategoriaServlet extends HttpServlet {

    private CategoriaDAO dao;

    @Override
    public void init() {
        dao = new CategoriaDAO();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) action = "list";

        try {
            switch (action) {
                case "new":
                    req.getRequestDispatcher("/view/categoria/form.jsp").forward(req, resp);
                    break;

                case "edit":
                    int idEdit = Integer.parseInt(req.getParameter("id"));
                    Categoria categoria = dao.buscarPorId(idEdit);
                    req.setAttribute("categoria", categoria);
                    req.getRequestDispatcher("/view/categoria/form.jsp").forward(req, resp);
                    break;

                case "delete":
                    int idDelete = Integer.parseInt(req.getParameter("id"));
                    dao.excluir(idDelete);
                    resp.sendRedirect(req.getContextPath() + "/categorias?action=list");
                    break;

                default:
                    req.setAttribute("lista", dao.listarTodos());
                    req.getRequestDispatcher("/view/categoria/lista.jsp").forward(req, resp);
            }
        } catch (Exception e) {
            throw new ServletException("Erro ao processar categoria", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            int id = req.getParameter("id") == null || req.getParameter("id").isEmpty() ? 0
                    : Integer.parseInt(req.getParameter("id"));
            String nome = req.getParameter("nome");
            String descricao = req.getParameter("descricao");

            Categoria categoria = new Categoria();
            categoria.setId(id);
            categoria.setNome(nome);
            categoria.setDescricao(descricao);

            if (id == 0) dao.salvar(categoria);
            else dao.atualizar(categoria);

            resp.sendRedirect(req.getContextPath() + "/categorias?action=list");
        } catch (Exception e) {
            throw new ServletException("Erro ao salvar categoria", e);
        }
    }
}
