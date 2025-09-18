package com.mycompany.despachodeabogados.persistencia;

import com.mycompany.despachodeabogados.logica.Abogado;
import com.mycompany.despachodeabogados.persistencia.exceptions.NonexistentEntityException;
import java.io.Serializable;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Query;
import javax.persistence.EntityNotFoundException;
import javax.persistence.Persistence;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;


public class AbogadoJpaController implements Serializable {

    public AbogadoJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;

     public AbogadoJpaController() {
        emf = Persistence.createEntityManagerFactory("DespAbogadosPU");
    }
    
    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Abogado abogado) {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            em.persist(abogado);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Abogado abogado) throws NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            abogado = em.merge(abogado);
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                int id = abogado.getId_abogado();
                if (findAbogado(id) == null) {
                    throw new NonexistentEntityException("The abogado with id " + id + " no longer exists.");
                }
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void destroy(int id) throws NonexistentEntityException {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Abogado abogado;
            try {
                abogado = em.getReference(Abogado.class, id);
                abogado.getId_abogado();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The abogado with id " + id + " no longer exists.", enfe);
            }
            em.remove(abogado);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Abogado> findAbogadoEntities() {
        return findAbogadoEntities(true, -1, -1);
    }

    public List<Abogado> findAbogadoEntities(int maxResults, int firstResult) {
        return findAbogadoEntities(false, maxResults, firstResult);
    }

    private List<Abogado> findAbogadoEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Abogado.class));
            Query q = em.createQuery(cq);
            if (!all) {
                q.setMaxResults(maxResults);
                q.setFirstResult(firstResult);
            }
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    public Abogado findAbogado(int id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Abogado.class, id);
        } finally {
            em.close();
        }
    }

    public int getAbogadoCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Abogado> rt = cq.from(Abogado.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
