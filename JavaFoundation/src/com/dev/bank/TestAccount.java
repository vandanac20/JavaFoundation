package com.dev.bank;

public class TestAccount {

	public static void main(String[] args) {
		Account acc = new Account();
		acc.viewDetails();
		
		Account acc1 = new Account("Adam",5000);
		acc1.viewDetails();
	}

}
