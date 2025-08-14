package com.dev.interfaces;

public class TestBankApplication {

	public static void main(String[] args) {
		HDFCBank h = new HDFCBank();
		h.credit();
		h.debit();
		h.calcInterest();
		h.checkMinBalance();
		h.deafultMethodDemo();
		Bank.staticMethodDemo();
		
		//upcasting
		Bank h1 = new HDFCBank();
		h1.credit();
		h1.debit();
		h1.calcInterest();

	}

}
