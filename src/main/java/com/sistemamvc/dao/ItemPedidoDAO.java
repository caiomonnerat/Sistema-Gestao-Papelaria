package com.sistemamvc.dao;

import com.sistemamvc.config.HibernateUtil;
import com.sistemamvc.model.ItemPedido;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import java.util.List;

public class ItemPedidoDAO extends GenericDAO<ItemPedido> {

    public ItemPedidoDAO() {
        super(ItemPedido.class);
    }

    public List<ItemPedido> listarPorPedido(int pedidoId) {
        EntityManager em = HibernateUtil.getEntityManager();
        try {
            TypedQuery<ItemPedido> query = em.createQuery(
                "SELECT i FROM ItemPedido i JOIN FETCH i.produto WHERE i.pedido.id = :pedidoId",
                ItemPedido.class
            );
            query.setParameter("pedidoId", pedidoId);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    public double somarTotalPorPedido(int pedidoId) {
        EntityManager em = HibernateUtil.getEntityManager();
        try {
            Double total = em.createQuery(
                "SELECT SUM(i.quantidade * i.preco) FROM ItemPedido i WHERE i.pedido.id = :pedidoId",
                Double.class
            ).setParameter("pedidoId", pedidoId)
            .getSingleResult();

            return total != null ? total : 0.0;
        } finally {
            em.close();
        }
    }
}
