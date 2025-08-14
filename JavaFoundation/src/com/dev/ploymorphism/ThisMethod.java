package com.dev.ploymorphism;

public class ThisMethod {
	
	int val1;
	int val2;
	
	public ThisMethod(int v1) {
		this.val1=v1;
		System.out.println("Single arg constructor");
	}
	
	public ThisMethod(int v1,int v2) {
		this(v1); // invoke the constructor ThisMethod(int v1)
		this.val2=v2;
		System.out.println("two arg constructor through constructore chaining");
	}
	
	void display() {
		System.out.println("Welcome to Deloitte");
	}
	void invoke() {
		this.display();
		method1();
	}
	
	static void method1() {
		System.out.println("I am satatic");
	}

	
	public static void main(String[] args) {
		
		ThisMethod obj= new ThisMethod(10);
		ThisMethod obj1= new ThisMethod(20,30);
		//obj.invoke();
		
		

	}

}
