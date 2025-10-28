package com.bankapp.view;

import com.bankapp.entity.*;
import com.bankapp.service.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AuthService authService = new AuthService();
        BankingService bankService = new BankingService();

        System.out.println("=== Welcome to Online Banking System ===");

        System.out.print("1. Register  2. Login: ");
        int ch = sc.nextInt();
        sc.nextLine();

        User user = null;
        Long id1 = null;

        if (ch == 1) {
            System.out.print("Full Name: "); 
            String name = sc.nextLine();
         
            sc.nextLine();
            System.out.print("Email: "); 
            String email = sc.nextLine();
            System.out.print("Password: ");
            String pass = sc.nextLine();
            List<BankAccount> accounts = new ArrayList<BankAccount>();
            User user1 = new User();
              user1.setAccounts(accounts);
              user1.setEmail(email);
              user1.setFullName(name);
              user1.setPassword(pass);

            if (authService.register(user1))
                System.out.println("Registration successful! Please login.");
            else
                System.out.println("Email already exists!");
        }else if(ch == 2) {
        	
        	 System.out.print("Email: "); 
             String email = sc.nextLine();
             System.out.print("Password: "); 
             String pass = sc.nextLine();
             user = authService.Login(email, pass);

             if (user == null) {
                 System.out.println("Invalid credentials!");
                 return;
             }

             System.out.println("Welcome, " + user.getFullName());
        	
        }else {
        	System.out.println("Enter valid option! ");
        	return;
        }

       

        while (true) {
            System.out.println("\n1.Create Account  2.Deposit  3.Withdraw  4.Transfer  5.Exit");
            int choice = sc.nextInt();
            
        
            
            switch (choice) {
                case 1:
                	BankAccount acc = new BankAccount();
                	

                		System.out.print("Account Type: ");
                        String type = sc.next();
                        System.out.print("Initial Balance: ");
                        double bal = sc.nextDouble();
                        List<Transactions> tx = new  ArrayList<Transactions>();
                        

                        acc.setBalance(bal);
                        acc.setType(type);
                        acc.setUser(user);
                        acc.setTransaction(tx);
                       id1 = bankService.createbankAccount(acc);
                       System.out.println("Account id! : " + id1);
                        System.out.println("Account created!");

                	
                  
                    
                    break;
                case 2:
                
                    System.out.print("Amount: ");
                    double amt = sc.nextDouble();
                    if(id1 == null) {
                    	System.out.println("Please create  the account first");
                    	return;
                    }
                    bankService.deposit(id1, amt);
                    System.out.println("Deposited successfully!");
                    break;
                case 3:
               
                    System.out.print("Amount: ");
                    amt = sc.nextDouble();
                    if (bankService.withdraw(id1, amt))
                        System.out.println("Withdraw successful!");
                    else
                        System.out.println("Insufficient balance!");
                    break;
                case 4:
                 
                    System.out.print("Transfer Account ID: ");
                    Long to = sc.nextLong();
                    System.out.print("Amount: ");
                    amt = sc.nextDouble();
                    if (bankService.transfer(id1, to, amt))
                        System.out.println("Transfer successful!");
                    else
                        System.out.println("Transfer failed!");
                    break;
                case 5:
                    System.out.println("Thank you for using the banking system!");
                    sc.close();
                    return;
            }
        }
    }
}
