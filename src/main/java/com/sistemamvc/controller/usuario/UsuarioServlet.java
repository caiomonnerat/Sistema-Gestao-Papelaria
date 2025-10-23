package com.sistemamvc.controller.usuario;

import com.sistemamvc.dao.UsuarioDAO;
import com.sistemamvc.model.Perfil;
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
                    req.getRequestDispatcher("/view/usuario/form.jsp").forward(req, resp);
                    break;

                case "edit":
                    int idEdit = Integer.parseInt(req.getParameter("id"));
                    req.setAttribute("usuario", dao.buscarPorId(idEdit));
                    req.getRequestDispatcher("/view/usuario/form.jsp").forward(req, resp);
                    break;

                case "delete":
                    int idDelete = Integer.parseInt(req.getParameter("id"));
                    dao.excluir(idDelete);
                    resp.sendRedirect(req.getContextPath() + "/usuarios?action=list");
                    break;

                default:
                    req.setAttribute("lista", dao.listarTodos());
                    req.getRequestDispatcher("/view/usuario/lista.jsp").forward(req, resp);
                    break;
            }
        } catch (Exception e) {
            throw new ServletException("Erro ao processar usuário", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            int id = req.getParameter("id") == null || req.getParameter("id").isEmpty() ? 0 
                     : Integer.parseInt(req.getParameter("id"));
            String nome = req.getParameter("nome");
            String email = req.getParameter("email");
            String senha = req.getParameter("senha");
            String perfilStr = req.getParameter("perfil");

            Perfil perfil = Perfil.valueOf(perfilStr);

            Usuario usuario = new Usuario(id, nome, email, senha, perfil);

            if (id == 0) dao.salvar(usuario);
            else dao.atualizar(usuario);

            resp.sendRedirect(req.getContextPath() + "/usuarios?action=list");
        } catch (Exception e) {
            throw new ServletException("Erro ao salvar usuário", e);
        }
    }
}
