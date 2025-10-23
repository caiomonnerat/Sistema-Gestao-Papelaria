package com.sistemamvc.test;

import com.sistemamvc.dao.CategoriaDAO;
import com.sistemamvc.model.Categoria;

public class TesteCategoria {
    public static void main(String[] args) {
        CategoriaDAO dao = new CategoriaDAO();

        Categoria c = new Categoria();
        c.setNome("Material de Estudo ");
        c.setDescricao("Itens de papelaria e estudo.");

        dao.salvar(c);

        System.out.println("Categoria salva com ID: " + c.getId());
    }
}
