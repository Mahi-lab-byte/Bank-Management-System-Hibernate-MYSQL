package com.bank.DAO;

import java.util.List;

import com.bank.entity.Account;
import com.bank.entity.Customer;
import com.bank.exception.BankException;
import com.bank.util.JPAUtil;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;

public class AccountDAO {

    public void createAccount(Customer customer, double initialBalance) throws BankException {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            // Check if the customer already has an account
            TypedQuery<Account> query = em.createQuery(
                "SELECT a FROM Account a WHERE a.customer.id = :customerId", Account.class);
            query.setParameter("customerId", customer.getId());

            Account existing = null;
            try {
                existing = query.getSingleResult();
            } catch (NoResultException e) {
                // no account exists – good to proceed
            }

            if (existing != null) {
                throw new BankException("Account already exists for this customer.");
            }

            Account newAccount = new Account(customer, initialBalance);

            tx.begin();
            em.persist(newAccount);
            tx.commit();
        } catch (BankException be) {
            if (tx.isActive()) tx.rollback();
            throw be;
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw new BankException("Failed to create account: " + e.getMessage());
        } finally {
            em.close();
        }
    }
    
    public void updateAccountBalance(int accountId, double newBalance) throws BankException {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            Account account = em.find(Account.class, accountId);
            if (account == null) {
                throw new BankException("Account not found with ID: " + accountId);
            }

            tx.begin();
            account.setBalance(newBalance);
            em.merge(account);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw new BankException("Failed to update account balance: " + e.getMessage());
        } finally {
            em.close();
        }
    }
    
    public List<Account> getAllAccounts() throws BankException {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Account> query = em.createQuery("SELECT a FROM Account a", Account.class);
            return query.getResultList();
        } catch (Exception e) {
            throw new BankException("Failed to retrieve accounts.");
        } finally {
            em.close();
        }
    }

    public Account getAccountById(int accountId) throws BankException {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(Account.class, accountId);
        } catch (Exception e) {
            throw new BankException("Error fetching account by ID.");
        } finally {
            em.close();
        }
    }

    public Account getAccountByCustomerId(int customerId) throws BankException {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Account> query = em.createQuery(
                "SELECT a FROM Account a WHERE a.customer.id = :customerId", Account.class);
            query.setParameter("customerId", customerId);
            return query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        } catch (Exception e) {
            throw new BankException("Error fetching account by customer ID.");
        } finally {
            em.close();
        }
    }
    
    public void deleteAccountById(int accountId) throws BankException {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            Account acc = em.find(Account.class, accountId);
            if (acc == null) {
                throw new BankException("Account not found with ID: " + accountId);
            }
            em.getTransaction().begin();
            em.remove(acc);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw new BankException("Failed to delete account.");
        } finally {
            em.close();
        }
    }

    public void deleteAccountByCustomerId(int customerId) throws BankException {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Account> query = em.createQuery(
                "SELECT a FROM Account a WHERE a.customer.id = :customerId", Account.class);
            query.setParameter("customerId", customerId);
            Account acc = query.getSingleResult();

            em.getTransaction().begin();
            em.remove(acc);
            em.getTransaction().commit();
        } catch (NoResultException e) {
            throw new BankException("Account not found for Customer ID: " + customerId);
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw new BankException("Failed to delete account.");
        } finally {
            em.close();
        }
    }

}
