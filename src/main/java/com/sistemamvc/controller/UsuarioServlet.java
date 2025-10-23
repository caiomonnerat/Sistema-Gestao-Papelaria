package com.sistemamvc.controller;

import com.sistemamvc.dao.UsuarioDAO;
import com.sistemamvc.model.Usuario;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class UsuarioServlet extends HttpServlet {

    private UsuarioDAO dao = new UsuarioDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) action = "list";

        try {
            switch (action) {
                case "new":
                    req.getRequestDispatcher("view/usuario-form.jsp").forward(req, resp);
                    break;
                case "edit":
                    int idEdit = Integer.parseInt(req.getParameter("id"));
                    req.setAttribute("usuario", dao.findById(idEdit));
                    req.getRequestDispatcher("view/usuario-form.jsp").forward(req, resp);
                    break;
                case "delete":
                    int idDelete = Integer.parseInt(req.getParameter("id"));
                    dao.delete(idDelete);
                    resp.sendRedirect("usuarios");
                    break;
                default:
                    req.setAttribute("lista", dao.findAll());
                    req.getRequestDispatcher("view/usuarios.jsp").forward(req, resp);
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
            String email = req.getParameter("email");
            String senha = req.getParameter("senha");
            String perfil = req.getParameter("perfil");

            Usuario usuario = new Usuario(id, nome, email, senha, perfil);
            dao.save(usuario);
            resp.sendRedirect("usuarios");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}

