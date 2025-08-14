package com.dev.inheritance;

public class TestInheritance {

	public static void main(String[] args) {
		SavingsAccount sacc= new SavingsAccount("SA1001",1000.0,5.0);
		sacc.deposit(500.0);
		System.out.println("the balance in the account after deposit: "+sacc.getBalance());
		sacc.addInterest();
		System.out.println("the balance in the account after interest: "+sacc.getBalance());
		sacc.withDraw(500);;
		System.out.println("the balance in the account after withdraw: "+sacc.getBalance());
		
		OverDraftAccount odacc=new OverDraftAccount("OD2003",20000.0,10000.0);
		System.out.println("the overdraft limit allowed is: "+odacc.getOverDraftLimit());
		
		odacc.withDraw(25000.0);
		System.out.println("the balance in the account after withdraw: "+odacc.getBalance());
		
		//upcasting
		Account odacc1=new OverDraftAccount("OD2005",10000.0,10000.0);
		odacc1.withDraw(500.0);
		System.out.println("the balance in the account after withdraw: "+odacc1.getBalance());
		
		SeniorCitizenSA scacc= new SeniorCitizenSA("sc3001",30000.0,5.0,2.0);
		scacc.scInterest();
		System.out.println("the balance in the account after interest: "+scacc.getBalance());
		
		
	}

}
