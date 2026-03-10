package sn.isi.com.exam_semester1.repository;

import jakarta.persistence.*;
import sn.isi.com.exam_semester1.entity.User;
import java.util.List;
import java.util.Optional;

public class UserRepository {

    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("PERSISTENCE");

    // Sauvegarder un user (inscription)
    public User sauvegarder(User user) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(user);
            em.getTransaction().commit();
            return user;
        } catch (Exception e) {
            em.getTransaction().rollback();
            return null;
        } finally {
            em.close();
        }
    }

    // Trouver un user par username (RG1, RG2)
    public Optional<User> trouverParUsername(String username) {
        EntityManager em = emf.createEntityManager();
        try {
            User user = em.createQuery(
                            "SELECT u FROM User u WHERE u.username = :username", User.class)
                    .setParameter("username", username)
                    .getSingleResult();
            return Optional.of(user);
        } catch (NoResultException e) {
            return Optional.empty();
        } finally {
            em.close();
        }
    }

    // Mettre à jour le statut (RG4)
    public void mettreAJourStatut(int id, sn.isi.com.exam_semester1.entity.Status status) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.createQuery("UPDATE User u SET u.status = :status WHERE u.id = :id")
                    .setParameter("status", status)
                    .setParameter("id", id)
                    .executeUpdate();
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
        } finally {
            em.close();
        }
    }

    // Trouver tous les users (RG13 — ORGANISATEUR)
    public List<User> trouverTous() {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery("SELECT u FROM User u ORDER BY u.username", User.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    // Trouver les users en ligne
    public List<User> trouverEnLigne() {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery(
                            "SELECT u FROM User u WHERE u.status = :status ORDER BY u.username", User.class)
                    .setParameter("status", sn.isi.com.exam_semester1.entity.Status.ONLINE)
                    .getResultList();
        } finally {
            em.close();
        }
    }
}