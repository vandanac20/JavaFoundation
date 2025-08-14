package com.dev.modifiers;

//default class

class Demo{
	
	public Demo(){
		System.out.println("I am default constructor");
	}
	
	int var; // default variable
	
	//default non static method
	void method() {
		System.out.println("I am default non static method");
		}
	
	static void method1() {
		System.out.println("I am default static method");
		}
}

public class AccessModifers {

	public static void main(String[] args) {
		Demo d=new Demo();
		d.var=10;
		d.method();
		Demo.method1();

	}

}
