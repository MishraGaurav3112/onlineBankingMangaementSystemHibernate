package com.bankapp.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;


@Entity
public class BankAccount {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long accountId;
	
	private String type;
	
	private double balance;
	
	@ManyToOne(cascade = CascadeType.ALL)
	private User user;
	
	
	
	@OneToMany(cascade =  CascadeType.ALL)
	private List<Transactions> transaction = new ArrayList();
	
	
	
	
	



	public Long getAccountId() {
		return accountId;
	}



	public void setAccountId(Long accountId) {
		this.accountId = accountId;
	}



	public BankAccount() {

	}



	public BankAccount(Long id, String type, double balance, User user, List<Transactions> transaction) {
		super();
		this.accountId = id;
		this.type = type;
		this.balance = balance;
		this.user = user;
		this.transaction = transaction;
	}






	public String getType() {
		return type;
	}



	public void setType(String type) {
		this.type = type;
	}



	public double getBalance() {
		return balance;
	}



	public void setBalance(double balance) {
		this.balance = balance;
	}



	public User getUser() {
		return user;
	}



	public void setUser(User user) {
		this.user = user;
	}



	public List<Transactions> getTransaction() {
		return transaction;
	}



	public void setTransaction(List<Transactions> transaction) {
		this.transaction = transaction;
	}
	
	

}

