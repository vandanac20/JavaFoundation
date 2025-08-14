package com.dev.interfaces;

public interface Bank {

	int minBalance=1000;// static and final
	
	//abstract method
	public void credit();
	public void debit();
	public void calcInterest();
	
	public static void staticMethodDemo() {
		System.out.println("I am a static method inside bank interface");
		
	}
	
	public default void deafultMethodDemo() {
		System.out.println("I am a default method inside bank interface");
		
	}
	
	

}
