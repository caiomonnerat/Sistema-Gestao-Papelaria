package com.sistemamvc.dao;

import com.sistemamvc.config.HibernateUtil;
import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import java.util.List;

public class GenericDAO<T> {

    private Class<T> classe;

    public GenericDAO(Class<T> classe) {
        this.classe = classe;
    }

    protected EntityManager getEntityManager() {
        return HibernateUtil.getEntityManager();
    }

    public T salvar(T entidade) {
        EntityManager em = getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(entidade);
            tx.commit();
            return entidade;
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            e.printStackTrace();
            throw new RuntimeException("Erro ao salvar entidade", e);
        } finally {
            em.close();
        }
    }

    public void atualizar(T entidade) {
        EntityManager em = getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.merge(entidade);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            e.printStackTrace();
            throw new RuntimeException("Erro ao atualizar entidade", e);
        } finally {
            em.close();
        }
    }

    public void excluir(Object id) {
        EntityManager em = getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            T entidade = em.find(classe, id);
            if (entidade != null) {
                em.remove(entidade);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            e.printStackTrace();
            throw new RuntimeException("Erro ao excluir entidade", e);
        } finally {
            em.close();
        }
    }

    public T buscarPorId(Object id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(classe, id);
        } finally {
            em.close();
        }
    }

    public List<T> listarTodos() {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery("FROM " + classe.getSimpleName(), classe).getResultList();
        } finally {
            em.close();
        }
    }
}
