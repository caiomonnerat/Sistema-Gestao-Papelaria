package com.sistemamvc.dao;

import com.sistemamvc.config.HibernateUtil;
import com.sistemamvc.model.Categoria;
import com.sistemamvc.model.Produto;

import javax.persistence.EntityManager;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProdutoDAO extends GenericDAO<Produto> {

    public ProdutoDAO() {
        super(Produto.class);
    }

    public Map<Categoria, List<Produto>> produtosPorCategoria() {
        EntityManager em = HibernateUtil.getEntityManager();
        try {
            List<Categoria> categorias = em.createQuery(
                "SELECT DISTINCT c FROM Categoria c " +
                "LEFT JOIN FETCH c.produtos " +
                "ORDER BY c.nome", Categoria.class
            ).getResultList();

            Map<Categoria, List<Produto>> map = new HashMap<>();

            for (Categoria cat : categorias) {
                map.put(cat, cat.getProdutos());
            }

            return map;

        } finally {
            em.close();
        }
    }

    @Override
    public List<Produto> listarTodos() {
        EntityManager em = HibernateUtil.getEntityManager();
        try {
            return em.createQuery(
                "SELECT DISTINCT p FROM Produto p " +
                "LEFT JOIN FETCH p.categoria " +
                "LEFT JOIN FETCH p.fornecedor " +
                "ORDER BY p.id", Produto.class
            ).getResultList();
        } finally {
            em.close();
        }
    }
}
