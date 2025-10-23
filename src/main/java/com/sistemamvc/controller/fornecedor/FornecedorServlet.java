package com.sistemamvc.controller.fornecedor;

import com.sistemamvc.dao.FornecedorDAO;
import com.sistemamvc.model.Fornecedor;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class FornecedorServlet extends HttpServlet {

    private FornecedorDAO dao;

    @Override
    public void init() {
        dao = new FornecedorDAO();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) action = "list";

        try {
            switch (action) {
                case "new":
                    req.getRequestDispatcher("/view/fornecedor/form.jsp").forward(req, resp);
                    break;

                case "edit":
                    int idEdit = Integer.parseInt(req.getParameter("id"));
                    Fornecedor fornecedor = dao.buscarPorId(idEdit);
                    req.setAttribute("fornecedor", fornecedor);
                    req.getRequestDispatcher("/view/fornecedor/form.jsp").forward(req, resp);
                    break;

                case "delete":
                    int idDelete = Integer.parseInt(req.getParameter("id"));
                    dao.excluir(idDelete);
                    resp.sendRedirect(req.getContextPath() + "/fornecedores?action=list");
                    break;

                default:
                    req.setAttribute("lista", dao.listarTodos());
                    req.getRequestDispatcher("/view/fornecedor/lista.jsp").forward(req, resp);
            }
        } catch (Exception e) {
            throw new ServletException("Erro ao processar fornecedor", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            int id = req.getParameter("id") == null || req.getParameter("id").isEmpty() ? 0
                    : Integer.parseInt(req.getParameter("id"));
            String nome = req.getParameter("nome");
            String cnpj = req.getParameter("cnpj");
            String telefone = req.getParameter("telefone");
            String endereco = req.getParameter("endereco");

            Fornecedor fornecedor = new Fornecedor();
            fornecedor.setId(id);
            fornecedor.setNome(nome);
            fornecedor.setCnpj(cnpj);
            fornecedor.setTelefone(telefone);
            fornecedor.setEndereco(endereco);

            if (id == 0) dao.salvar(fornecedor);
            else dao.atualizar(fornecedor);

            resp.sendRedirect(req.getContextPath() + "/fornecedores?action=list");
        } catch (Exception e) {
            throw new ServletException("Erro ao salvar fornecedor", e);
        }
    }
}
