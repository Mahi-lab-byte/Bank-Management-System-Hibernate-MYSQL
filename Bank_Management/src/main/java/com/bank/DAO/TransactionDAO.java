package com.bank.DAO;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.bank.entity.Account;
import com.bank.entity.Transaction;
import com.bank.exception.BankException;
import com.bank.util.JPAUtil;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class TransactionDAO {

    public void deposit(int accountId, double amount) throws BankException {
        if (amount <= 0) {
            throw new BankException("Deposit amount must be greater than zero.");
        }

        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            Account account = em.find(Account.class, accountId);

            if (account == null) {
                throw new BankException("Account not found with ID: " + accountId);
            }

            tx.begin();

            // Update account balance
            double newBalance = account.getBalance() + amount;
            account.setBalance(newBalance);
            em.merge(account);

            // Create transaction record
            Transaction transaction = new Transaction(account, amount, "DEPOSIT");
            em.persist(transaction);

            tx.commit();
        } catch (BankException be) {
            if (tx.isActive()) tx.rollback();
            throw be;
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw new BankException("Failed to deposit money: " + e.getMessage());
        } finally {
            em.close();
        }
    }
    
    public void withdraw(int accountId, double amount) throws BankException {
        if (amount <= 0) {
            throw new BankException("Withdrawal amount must be greater than zero.");
        }

        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            Account account = em.find(Account.class, accountId);
            if (account == null) {
                throw new BankException("Account not found with ID: " + accountId);
            }

            if (account.getBalance() < amount) {
                throw new BankException("Insufficient balance in the account.");
            }

            tx.begin();
            double newBalance = account.getBalance() - amount;
            account.setBalance(newBalance);
            em.merge(account);

            Transaction transaction = new Transaction(account, amount, "WITHDRAW");
            em.persist(transaction);

            tx.commit();
        } catch (BankException be) {
            if (tx.isActive()) tx.rollback();
            throw be;
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw new BankException("Failed to withdraw money: " + e.getMessage());
        } finally {
            em.close();
        }
    }
    
    public void transferFunds(int fromAccountId, int toAccountId, double amount) throws BankException {
        if (amount <= 0) {
            throw new BankException("Transfer amount must be greater than zero.");
        }

        if (fromAccountId == toAccountId) {
            throw new BankException("Source and destination accounts must be different.");
        }

        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            Account fromAccount = em.find(Account.class, fromAccountId);
            Account toAccount = em.find(Account.class, toAccountId);

            if (fromAccount == null || toAccount == null) {
                throw new BankException("One or both accounts not found.");
            }

            if (fromAccount.getBalance() < amount) {
                throw new BankException("Insufficient balance in source account.");
            }

            tx.begin();

            // Deduct from source
            fromAccount.setBalance(fromAccount.getBalance() - amount);
            em.merge(fromAccount);

            // Add to destination
            toAccount.setBalance(toAccount.getBalance() + amount);
            em.merge(toAccount);

            // Create transaction records
            Transaction withdrawTransaction = new Transaction(fromAccount, amount, "TRANSFER_OUT");
            Transaction depositTransaction = new Transaction(toAccount, amount, "TRANSFER_IN");

            em.persist(withdrawTransaction);
            em.persist(depositTransaction);

            tx.commit();
        } catch (BankException be) {
            if (tx.isActive()) tx.rollback();
            throw be;
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw new BankException("Transfer failed: " + e.getMessage());
        } finally {
            em.close();
        }
    }
    
    public List<Transaction> getAllTransactions() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("SELECT t FROM Transaction t ORDER BY t.transactionTime DESC", Transaction.class)
                     .getResultList();
        } finally {
            em.close();
        }
    }
    
    public List<Transaction> getTransactionsByType(String type) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("SELECT t FROM Transaction t WHERE t.type = :type ORDER BY t.transactionTime DESC", Transaction.class)
                     .setParameter("type", type.toUpperCase())
                     .getResultList();
        } finally {
            em.close();
        }
    }
    
    public List<Transaction> getTransactionsByAccountId(int accountId) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("SELECT t FROM Transaction t WHERE t.account.accountId = :accountId ORDER BY t.transactionTime DESC", Transaction.class)
                     .setParameter("accountId", accountId)
                     .getResultList();
        } finally {
            em.close();
        }
    }
    
    public List<Transaction> getTransactionsByCustomerId(int customerId) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("SELECT t FROM Transaction t WHERE t.account.customer.customerId = :customerId ORDER BY t.transactionTime DESC", Transaction.class)
                     .setParameter("customerId", customerId)
                     .getResultList();
        } finally {
            em.close();
        }
    }
    
    public List<Transaction> getMiniStatement(int accountId, int limit) {
        EntityManager em = JPAUtil.getEntityManager();
        List<Transaction> transactions = null;

        try {
            String jpql = "SELECT t FROM Transaction t WHERE t.account.accountId = :accountId ORDER BY t.transactionTime DESC";
            transactions = em.createQuery(jpql, Transaction.class)
                             .setParameter("accountId", accountId)
                             .setMaxResults(limit)
                             .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            em.close();
        }

        return transactions;
    }
    
    public List<Transaction> getTransactionsByDateRange(int accountId, LocalDateTime startDate, LocalDateTime endDate) {
        EntityManager em = JPAUtil.getEntityManager();
        List<Transaction> transactions = null;

        try {
            String jpql = "SELECT t FROM Transaction t WHERE t.account.accountId = :accountId AND t.transactionTime BETWEEN :start AND :end ORDER BY t.transactionTime DESC";
            transactions = em.createQuery(jpql, Transaction.class)
                             .setParameter("accountId", accountId)
                             .setParameter("start", startDate)
                             .setParameter("end", endDate)
                             .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            em.close();
        }

        return transactions;
    }
    
    public Map<String, Double> getDepositWithdrawSummaryByAccountId(int accountId) {
        EntityManager em = JPAUtil.getEntityManager();
        Map<String, Double> summary = new HashMap<>();

        try {
            String jpql = "SELECT t.type, SUM(t.amount) FROM Transaction t WHERE t.account.accountId = :accId AND t.type IN ('DEPOSIT', 'WITHDRAW') GROUP BY t.type";
            List<Object[]> results = em.createQuery(jpql, Object[].class)
                                       .setParameter("accId", accountId)
                                       .getResultList();

            for (Object[] row : results) {
                String type = (String) row[0];
                Double total = (Double) row[1];
                summary.put(type, total);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            em.close();
        }

        return summary;
    }

}
