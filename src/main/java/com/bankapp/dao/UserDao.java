package com.bankapp.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;

import com.bankapp.entity.User;

public class UserDao {
	
	
	private final EntityManagerFactory   entityManagerFactory = Persistence.createEntityManagerFactory("BankingApp");

	
	
	public void saveUser(User user) {
		  EntityManager em = entityManagerFactory.createEntityManager();
		 EntityTransaction  et = em.getTransaction();
		
		try {
			
			et.begin();
			em.persist(user);
			et.commit();
		}catch (Exception e) {
			if(et.isActive()) {
				et.rollback();
				
			}
			e.printStackTrace();
			
		}finally {
			em.close();
		}
		
	
		
		
	}

	
	
	public User getByEmail(String email) {
		  EntityManager em = entityManagerFactory.createEntityManager();
		   User user = null;
		   
		   try {
			   TypedQuery<User> query = em.createQuery(
					   "SELECT u FROM User u WHERE u.email = :email", User.class);
			   
			   query.setParameter("email", email);
			   user = query.getSingleResult();
			   
		   }catch (Exception e) {
			// TODO: handle exception
			   e.printStackTrace();
		}finally {
			em.close();
		}
		
		
		
		
		return user;
		
		
	}
}
