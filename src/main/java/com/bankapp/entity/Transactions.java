package com.bankapp.entity;

import java.time.LocalDateTime;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;

@Entity
public class Transactions {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long transactionId;
	
	private String transactionType;
	
	private LocalDateTime date;
	
	private double amount;
	
	
	
	
	@ManyToOne(cascade = CascadeType.ALL)
	private BankAccount bankAccount;
	
	
	public Transactions() {

	}



	public Transactions(Long transactionId, String transactionType, LocalDateTime date, double ammount,
			BankAccount bankAccount) {
		super();
		this.transactionId = transactionId;
		this.transactionType = transactionType;
		this.date = date;
		this.amount = ammount;
		this.bankAccount = bankAccount;
	}







	public Transactions(double money, String string, BankAccount currAcc) {
		// TODO Auto-generated constructor stub
		this.transactionId = transactionId;
		this.transactionType = string;
		this.date = date;
		this.amount = money;
		this.bankAccount = currAcc;
		
	}



	public Long getTransactionId() {
		return transactionId;
	}



	public void setTransactionId(Long transactionId) {
		this.transactionId = transactionId;
	}



	public String getTransactionType() {
		return transactionType;
	}



	public void setTransactionType(String transactionType) {
		this.transactionType = transactionType;
	}



	public LocalDateTime getDate() {
		return date;
	}



	public void setDate(LocalDateTime date) {
		this.date = date;
	}



	public double getAmount() {
		return amount;
	}



	public void setAmount(double ammount) {
		this.amount = ammount;
	}



	public BankAccount getBankAccount() {
		return bankAccount;
	}



	public void setBankAccount(BankAccount bankAccount) {
		this.bankAccount = bankAccount;
	}
	
	
	
	
	

}

