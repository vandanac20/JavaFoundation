package com.dev.inheritance;

public class SeniorCitizenSA extends SavingsAccount {

	private double additionInterest;
	
	public SeniorCitizenSA(String accountNumber, double balance, double interestRate, double additionInterest) {
		super(accountNumber, balance, interestRate);
		this.additionInterest= additionInterest;
	}
	
	public void scInterest() {
		double interest=getBalance()*additionInterest/100;
		deposit(interest);
	}

}
