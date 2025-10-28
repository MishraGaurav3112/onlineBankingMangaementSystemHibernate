package com.bankapp.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;
import javax.transaction.Transaction;
import com.bankapp.entity.Transactions;

import com.bankapp.entity.BankAccount;
import com.bankapp.entity.Transactions;

public class TransactionDao {
	
	private final EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("BankingApp");
	
	public void saveTransactions(Transactions transaction) {
		
		  EntityManager em = entityManagerFactory.createEntityManager();
	       EntityTransaction  et = em.getTransaction();
	       
	       try {
	    	   et.begin();
	    	   
	    	
	           BankAccount managedAccount = em.find(BankAccount.class, transaction.getBankAccount().getAccountId());
	           transaction.setBankAccount(managedAccount);

	           em.merge(transaction);
	         
	  
	    	 
	    	   et.commit();
	       }catch (Exception e) {
				// TODO: handle exception
				if(et.isActive()) {
					et.rollback();
				}
				e.printStackTrace();
			}finally {
				em.close();
			}
	}
	
	 public List<Transaction> getTransactionsByAccountId(Long accId) {
	        EntityManager em = entityManagerFactory.createEntityManager();
	        List<Transaction> list = null;
	        try {
	            TypedQuery<Transaction> query = em.createQuery(
	                    "SELECT t FROM Transaction t WHERE t.bankAccount.accountId = :accId ORDER BY t.dateTime DESC",
	                    Transaction.class);
	            query.setParameter("accId", accId);
	            list = query.getResultList();
	        } catch (Exception e) {
	            e.printStackTrace();
	        } finally {
	            em.close();
	        }
	        return list;
	    }
}
