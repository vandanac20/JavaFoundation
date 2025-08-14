package com.dev.ploymorphism;


public class TestConstructorOverloading {

	public static void main(String[] args) {
		Employee emp= new Employee();
		emp.viewDetails();
		
		Employee emp1= new Employee("Smith");
		emp1.viewDetails();
		
		Employee emp2= new Employee("Bob","Analyst", 50000);
		emp2.viewDetails();
		
		Employee emp3= new Employee(111,"Analyst", "Smith", 50000,45);
		emp3.viewDetails();

	}

}
