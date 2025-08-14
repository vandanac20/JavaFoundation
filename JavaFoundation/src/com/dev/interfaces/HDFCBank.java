package com.dev.interfaces;

public class HDFCBank implements Bank{
	
	int minBalance=2000;

	@Override
	public void credit() {
		System.out.println("HDFC - Credit method");
		
	}

	@Override
	public void debit() {
		System.out.println("HDFC - debit method");
		
	}

	@Override
	public void calcInterest() {
		System.out.println("HDFC - Calculate Interest 2%");
		
	}
	
	public void fundTxnNEFT() {
		System.out.println("HDFC - Fund Transfer using NEFT");
	}
	
	public void payUtilityBill() {
		System.out.println("HDFC - Pay Utility Bill");
	}
	
	public void checkMinBalance() {
		System.out.println("The Minimun balance is: "+minBalance);
	}

	

}
