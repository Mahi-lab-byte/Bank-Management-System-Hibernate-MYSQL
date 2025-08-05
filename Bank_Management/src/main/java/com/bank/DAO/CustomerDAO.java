package com.bank.DAO;

import java.util.List;

import com.bank.entity.Customer;
import com.bank.exception.BankException;
import com.bank.util.JPAUtil;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;

public class CustomerDAO 
{
	
	public Customer login(String email, String password) throws BankException {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            TypedQuery<Customer> query = em.createQuery(
                "SELECT c FROM Customer c WHERE c.email = :email AND c.password = :password", Customer.class);
            query.setParameter("email", email);
            query.setParameter("password", password);

            return query.getSingleResult();

        } catch (NoResultException e) {
            throw new BankException("Invalid email or password.");
        } catch (Exception e) {
            throw new BankException("Error during customer login: " + e.getMessage());
        } finally {
            em.close();
        }
    }

    public void registerCustomer(Customer customer) throws BankException 
    {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            if(isEmailExists(customer.getEmail())) 
            {
                throw new BankException("Email already exists.");
            }

            if(isMobileExists(customer.getMobile())) 
            {
                throw new BankException("Mobile number already exists.");
            }

            em.getTransaction().begin();
            em.persist(customer);
            em.getTransaction().commit();

        } 
        catch (Exception e) 
        {
            if (em.getTransaction().isActive()) 
            {
                em.getTransaction().rollback();
            }
            throw new BankException("Error while registering customer: " + e.getMessage());
        } 
        finally 
        {
            em.close();
        }
    }

    public boolean isEmailExists(String email) 
    {
        EntityManager em = JPAUtil.getEntityManager();
        try 
        {
            TypedQuery<Customer> query = em.createQuery(
                "SELECT c FROM Customer c WHERE c.email = :email", Customer.class);
            query.setParameter("email", email);
            query.getSingleResult();
            return true;
        } 
        catch (NoResultException e) 
        {
            return false;
        } 
        finally 
        {
            em.close();
        }
    }

    public boolean isMobileExists(String mobile) 
    {
        EntityManager em = JPAUtil.getEntityManager();
        try 
        {
            TypedQuery<Customer> query = em.createQuery(
                "SELECT c FROM Customer c WHERE c.mobile = :mobile", Customer.class);
            query.setParameter("mobile", mobile);
            query.getSingleResult();
            return true;
        } 
        catch (NoResultException e) 
        {
            return false;
        } 
        finally 
        {
            em.close();
        }
    }
    
    public void updateCustomer(int customerId, String newName, String newEmail, String newMobile) throws BankException {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            Customer customer = em.find(Customer.class, customerId);

            if (customer == null) {
                throw new BankException("Customer with ID " + customerId + " not found.");
            }

            customer.setName(newName);
            customer.setEmail(newEmail);
            customer.setMobile(newMobile);

            em.merge(customer);  // optional but safe
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw new BankException("Error updating customer: " + e.getMessage());
        } finally {
            em.close();
        }
    }
    
    public Customer getCustomerById(int id) throws BankException {
        EntityManager em = null;
        try {
            em = JPAUtil.getEntityManager();
            Customer customer = em.find(Customer.class, id);
            if (customer == null) {
                throw new BankException("Customer with ID " + id + " not found.");
            }
            return customer;
        } finally {
            if (em != null) em.close();
        }
    }

    public Customer getCustomerByEmail(String email) throws BankException {
        EntityManager em = null;
        try {
            em = JPAUtil.getEntityManager();
            TypedQuery<Customer> query = em.createQuery(
                "SELECT c FROM Customer c WHERE c.email = :email", Customer.class);
            query.setParameter("email", email);
            List<Customer> result = query.getResultList();
            if (result.isEmpty()) {
                throw new BankException("Customer with email " + email + " not found.");
            }
            return result.get(0);
        } finally {
            if (em != null) em.close();
        }
    }

    public Customer getCustomerByMobile(String mobile) throws BankException {
        EntityManager em = null;
        try {
            em = JPAUtil.getEntityManager();
            TypedQuery<Customer> query = em.createQuery(
                "SELECT c FROM Customer c WHERE c.mobile = :mobile", Customer.class);
            query.setParameter("mobile", mobile);
            List<Customer> result = query.getResultList();
            if (result.isEmpty()) {
                throw new BankException("Customer with mobile " + mobile + " not found.");
            }
            return result.get(0);
        } finally {
            if (em != null) em.close();
        }
    }

    
 // Delete by ID
    public void deleteCustomerById(int id) throws BankException {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            Customer customer = em.find(Customer.class, id);
            if (customer == null) {
                throw new BankException("Customer not found with ID: " + id);
            }

            em.getTransaction().begin();
            em.remove(customer);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw new BankException("Error deleting by ID: " + e.getMessage());
        } finally {
            em.close();
        }
    }

    // Delete by Email
    public void deleteCustomerByEmail(String email) throws BankException {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Customer> query = em.createQuery("SELECT c FROM Customer c WHERE c.email = :email", Customer.class);
            query.setParameter("email", email);
            Customer customer = query.getSingleResult();

            em.getTransaction().begin();
            em.remove(customer);
            em.getTransaction().commit();
        } catch (NoResultException e) {
            throw new BankException("No customer found with email: " + email);
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw new BankException("Error deleting by email: " + e.getMessage());
        } finally {
            em.close();
        }
    }

    // Delete by Mobile
    public void deleteCustomerByMobile(String mobile) throws BankException {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Customer> query = em.createQuery("SELECT c FROM Customer c WHERE c.mobile = :mobile", Customer.class);
            query.setParameter("mobile", mobile);
            Customer customer = query.getSingleResult();

            em.getTransaction().begin();
            em.remove(customer);
            em.getTransaction().commit();
        } catch (NoResultException e) {
            throw new BankException("No customer found with mobile: " + mobile);
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw new BankException("Error deleting by mobile: " + e.getMessage());
        } finally {
            em.close();
        }
    }


    public List<Customer> getAllCustomers() throws BankException {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            TypedQuery<Customer> query = em.createQuery("SELECT c FROM Customer c", Customer.class);
            return query.getResultList();
        } catch (Exception e) {
            throw new BankException("Error fetching customers: " + e.getMessage());
        } finally {
            em.close();
        }
    }
}