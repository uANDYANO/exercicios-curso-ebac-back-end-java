package br.com.andyano.repository;

import br.com.andyano.domain.Chamado;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.List;

public class ChamadoRepository {

    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("PU_Chamados");

    public Chamado salvar(Chamado c) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(c);
            em.getTransaction().commit();
            return c;
        } finally {
            em.close();
        }
    }

    public Chamado buscarPorId(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.find(Chamado.class, id);
        } finally {
            em.close();
        }
    }

    public List<Chamado> listarTodos() {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery("FROM Chamado", Chamado.class).getResultList();
        } finally {
            em.close();
        }
    }

    public Chamado atualizar(Chamado c) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Chamado merged = em.merge(c);
            em.getTransaction().commit();
            return merged;
        } finally {
            em.close();
        }
    }

    public void deletar(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Chamado c = em.find(Chamado.class, id);
            if (c != null) em.remove(c);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }
}
