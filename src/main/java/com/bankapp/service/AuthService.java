package com.bankapp.service;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import com.bankapp.entity.Transactions;


import com.bankapp.dao.UserDao;
import com.bankapp.entity.User;

public class AuthService {
	
	private final UserDao userDao = new UserDao();
	
	
	public boolean register(User user) {
		
		if(userDao.getByEmail(user.getEmail()) != null) return  false;
		
		userDao.saveUser(user);
		
		return true;
		
		
	}
	
	public User  Login(String email, String password) {
		User user = null;
		
		if(userDao.getByEmail(email) != null) {
			user =userDao.getByEmail(email);
			if(user.getEmail().equals(email) && user.getPassword().equals(password)) {
				return user;
			}
		}
		
		return null;
		
		
		
	}
	
	public User attachUser(User user) {
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("BankingApp");
		EntityManager em = entityManagerFactory.createEntityManager();
	    return em.find(User.class, user.getUserId());
	}

	

}
