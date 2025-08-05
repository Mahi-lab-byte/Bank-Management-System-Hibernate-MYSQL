package com.bank.DAO;

import com.bank.entity.Admin;
import com.bank.exception.BankException;
import com.bank.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;
import java.util.List;

public class AdminDAO {

    public void addAdmin(String username, String password) throws BankException {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            // Check existing admin count
            TypedQuery<Long> query = em.createQuery("SELECT COUNT(a) FROM Admin a", Long.class);
            long count = query.getSingleResult();

            if (count >= 3) {
                throw new BankException("Only 3 admins allowed. Cannot add more.");
            }

            // Check if username already exists
            TypedQuery<Admin> checkUser = em.createQuery("SELECT a FROM Admin a WHERE a.username = :username", Admin.class);
            checkUser.setParameter("username", username);
            List<Admin> existing = checkUser.getResultList();

            if (!existing.isEmpty()) {
                throw new BankException("Username already exists.");
            }

            tx.begin();
            Admin admin = new Admin(username, password);
            em.persist(admin);
            tx.commit();
        } catch (BankException be) {
            if (tx.isActive()) tx.rollback();
            throw be;
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw new BankException("Failed to add admin: " + e.getMessage());
        } finally {
            em.close();
        }
    }

    public boolean validateAdmin(String username, String password) {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            TypedQuery<Admin> query = em.createQuery(
                "SELECT a FROM Admin a WHERE a.username = :username AND a.password = :password",
                Admin.class);
            query.setParameter("username", username);
            query.setParameter("password", password);

            List<Admin> result = query.getResultList();
            return !result.isEmpty();
        } finally {
            em.close();
        }
    }
}
