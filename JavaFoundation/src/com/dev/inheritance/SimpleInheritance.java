package com.dev.inheritance;

//parent class
class ClassA{
	
	int i=10;
	public ClassA() {
		System.out.println("Default constructor of Class A");
	}
	
	public void parentMethod() {
		System.out.println("Class A- Parent Method");
		}
	
}

//child class
class ClassB extends ClassA{
	
	int j=20;
	
	public ClassB() {//call constructor of parent class
		super();
		System.out.println("Default constructor of Class B");
	}
	
	public void childMethod() {
		parentMethod();
		System.out.println("Class B- Child Method");
		}
	public void add() {
		System.out.println(i+j);
	}
	
}


public class SimpleInheritance {

	public static void main(String[] args) {
		
		//obj has relationship with classA
		ClassA obj= new ClassA();
		obj.parentMethod();
		
		System.out.println("*************************");
		ClassB objB= new ClassB();
		objB.childMethod();
		objB.parentMethod();
		System.out.println("*************************");
		objB.add();

		
		

	}

}
