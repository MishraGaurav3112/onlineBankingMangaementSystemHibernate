package com.bankapp.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import com.bankapp.entity.BankAccount;

public class BankAccountDao {
	
	private final EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("BankingApp");
	BankAccount managedAcc = null;
	
	
	public BankAccount savebankAccount(BankAccount ac) {
		
		EntityManager em = entityManagerFactory.createEntityManager();
		EntityTransaction et = em.getTransaction();
	
		
		try {
			et.begin();
			 managedAcc = em.merge(ac);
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
		
		return  managedAcc;
		
	}
	
	public BankAccount findById(Long accId) {
		
		EntityManager em = entityManagerFactory.createEntityManager();
		EntityTransaction et = em.getTransaction();
		BankAccount acc = null;
		
		try {
			et.begin();
			acc = em.find(BankAccount.class, accId);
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
		
		return acc;
		
	}
	
	public void updateAccount(BankAccount ac) {
		
		EntityManager em = entityManagerFactory.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		try {
			et.begin();
			em.merge(ac);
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
	
	
	


}
