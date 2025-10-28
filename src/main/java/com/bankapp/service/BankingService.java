package com.bankapp.service;

import java.time.LocalDateTime;
import java.util.List;

import javax.transaction.Transaction;

import com.bankapp.dao.BankAccountDao;
import com.bankapp.dao.TransactionDao;
import com.bankapp.entity.BankAccount;
import com.bankapp.entity.Transactions;



public class BankingService {
	
	
	private BankAccountDao bankAccountDao = new BankAccountDao();
	 
	private TransactionDao transactionDao = new TransactionDao();
	
	
	public Long createbankAccount(BankAccount acc) {
		  BankAccount savedAcc = bankAccountDao.savebankAccount(acc);
		    return savedAcc.getAccountId(); // <-- now ID will not be null
		
	}
	
	public void deposit(long accId, double money) {
	    BankAccount currAcc = bankAccountDao.findById(accId);
	    if (currAcc == null) {
	        System.out.println("Account not found!");
	        return;
	    }

	    currAcc.setBalance(currAcc.getBalance() + money);
	    bankAccountDao.updateAccount(currAcc);

	    Transactions tx = new Transactions();
	    tx.setAmount(money);;
	    tx.setBankAccount(currAcc);
	    tx.setTransactionType("deposit");
	    tx.setDate(LocalDateTime.now());
	    transactionDao.saveTransactions(tx);

	    System.out.println("Deposit successful! New Balance: " + currAcc.getBalance());
	}


	 public boolean withdraw(Long accId, double amount) {
		 BankAccount currAcc = bankAccountDao.findById(accId);
			
			
			if (currAcc == null) {
			    System.out.println("Account not found!");
			    return false;
			}
			
			double bal1 = currAcc.getBalance();
			
	        if (bal1 < amount) return false;
	        
	        currAcc.setBalance(bal1 - amount);
	        bankAccountDao.updateAccount(currAcc);
	        
	        Transactions tx = new Transactions();
			 tx.setAmount(amount);
			 tx.setBankAccount(currAcc);
			 tx.setTransactionType("witdraw");
			 tx.setDate(LocalDateTime.now());
			 
			
			transactionDao.saveTransactions(tx);
	        
	        
	        transactionDao.saveTransactions(tx);
	        
	        System.out.println("Deposit successful! New Balance: " + currAcc.getBalance());
	        
           return true;
	    }

	    public boolean transfer(Long fromAccId, Long toAccId, double amount) {
	    	
	        BankAccount from = bankAccountDao.findById(fromAccId);
	        BankAccount to = bankAccountDao.findById(toAccId);
	        if (from.getBalance() < amount) return false;
	        from.setBalance(from.getBalance() - amount);
	        to.setBalance(to.getBalance() + amount);
	        bankAccountDao.updateAccount(from);
	        bankAccountDao.updateAccount(to);
	        
	        Transactions tx = new Transactions();
			 tx.setAmount(amount);
			 tx.setBankAccount(from);
			 tx.setTransactionType("withdraw");
			 tx.setDate(LocalDateTime.now());
			 
			transactionDao.saveTransactions(tx);
			
			 Transactions tx1= new Transactions();
			 tx1.setAmount(amount);
			 tx1.setBankAccount(to);
			 tx1.setTransactionType("deposit");
			 tx1.setDate(LocalDateTime.now());
			 
			
			 
			transactionDao.saveTransactions(tx1);
			
			   System.out.println("Deposit successful! New Balance: " + from.getBalance());
			   System.out.println("Deposit successful! New Balance: " + to.getBalance());
	        
	        

	        return true;
	    }

	    public List<Transaction> getTransactions(Long accId) {
	        return transactionDao.getTransactionsByAccountId(accId);
	    }
}
