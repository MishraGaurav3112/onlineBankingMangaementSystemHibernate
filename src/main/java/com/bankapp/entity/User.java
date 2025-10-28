package com.bankapp.entity;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;


@Entity
@Table(name = "users")   // ✅ renamed from "User" to "users"
public class User {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
     private Long userId;
	

	@Column(nullable = false)
	private String fullName;
	
	@Column(nullable =  false, unique = true)
	private String email;
	
	@Column(nullable = false)
	private String password;
	
	
	@OneToMany( cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	List<BankAccount> accounts;

	
	

	public User() {

	}


	public User(Long id, String fullName, String email, String password, List<BankAccount> accounts) {
	
		this.userId = id;
		this.fullName = fullName;
		this.email = email;
		this.password = password;
		this.accounts = accounts;
	}

   
    
    

	public User(String name, String email2, String password2) {
		// TODO Auto-generated constructor stub
	}


	public Long getUserId() {
		return userId;
	}


	public void setUserId(Long userId) {
		this.userId = userId;
	}


	public List<BankAccount> getAccounts() {
		return accounts;
	}


	public void setAccounts(List<BankAccount> accounts) {
		this.accounts = accounts;
	}


	public String getFullName() {
		return fullName;
	}


	public void setFullName(String fullName) {
		this.fullName = fullName;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public String getPassword() {
		return password;
	}


	public void setPassword(String password) {
		this.password = password;
	}


	
	
	
	
	
	

}


