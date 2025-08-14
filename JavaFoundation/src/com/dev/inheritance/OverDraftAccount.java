package com.dev.inheritance;

public class OverDraftAccount extends Account{
	
	private double overdraftLimit;
	
	public OverDraftAccount(String accountNumber, double balance, double overdraftLimit) {
		super(accountNumber, balance);
		this.overdraftLimit=overdraftLimit;
		
	}
	
	public double  getOverDraftLimit() {
		return overdraftLimit;
	}
	
	@Override
	public void withDraw(double amount) {
		if (amount>0 && amount<=getBalance()+overdraftLimit) {
			super.withDraw(amount);
		}
	}

	

}
