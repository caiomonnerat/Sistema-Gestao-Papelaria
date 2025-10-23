package com.sistemamvc.test;

import javax.persistence.EntityManager;
import com.sistemamvc.config.HibernateUtil;

public class TesteConexaoHibernate {
    public static void main(String[] args) {
        EntityManager em = HibernateUtil.getEntityManager();
        System.out.println("Conexão aberta? " + em.isOpen());
        em.close();
        HibernateUtil.close();
    }
}
