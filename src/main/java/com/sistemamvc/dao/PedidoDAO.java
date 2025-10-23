package com.sistemamvc.dao;

import com.sistemamvc.config.HibernateUtil;
import com.sistemamvc.model.Pedido;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import java.util.List;

public class PedidoDAO extends GenericDAO<Pedido> {

    public PedidoDAO() {
        super(Pedido.class);
    }

    public double valorTotalPedidos() {
        EntityManager em = HibernateUtil.getEntityManager();
        try {
            TypedQuery<Double> query = em.createQuery(
                "SELECT SUM(p.valorTotal) FROM Pedido p", Double.class);
            Double resultado = query.getSingleResult();
            return resultado != null ? resultado : 0.0;
        } finally {
            em.close();
        }
    }

    public List<Pedido> listarTodosComUsuario() {
        EntityManager em = HibernateUtil.getEntityManager();
        try {
            TypedQuery<Pedido> query = em.createQuery(
                "SELECT p FROM Pedido p JOIN FETCH p.usuario", Pedido.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
}
