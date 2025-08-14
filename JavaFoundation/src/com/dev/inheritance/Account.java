package com.dev.inheritance;

public class Account {
	
	private String accountNumber;
	private double balance;
	
	public Account(String accountNumber, double balance) {
		this.accountNumber=accountNumber;
		this.balance=balance;
	}
	
	public String getAcccountNumber() {
		return accountNumber;
	}
	
	public double getBalance() {
		return balance;
	}
	
	public void deposit(double amount) {
		if(amount>0) {
			balance+=amount;
		}
	}
		
	public void withDraw(double amount) {
		if(amount>0 && amount<=balance) {
			balance-=amount;
		}
	}
}

