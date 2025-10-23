package com.sistemamvc.dao;

import com.sistemamvc.model.Perfil;
import com.sistemamvc.model.Usuario;

import javax.persistence.EntityManager;
import java.util.List;

public class UsuarioDAO extends GenericDAO<Usuario> {

    public UsuarioDAO() {
        super(Usuario.class);
    }

    public List<Usuario> listarPorPerfil(Perfil perfil) {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery("SELECT u FROM Usuario u WHERE u.perfil = :perfil", Usuario.class)
                     .setParameter("perfil", perfil)
                     .getResultList();
        } finally {
            em.close();
        }
    }
}
