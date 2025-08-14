package com.dev.employeehierarchy;

public class TestEmployee {

	public static void main(String[] args) {
		EmployeeD e=new EmployeeD("Vandana", 30000);
		e.calculateBonus();
		e.displayBonus();
		
		Manager m= new Manager("Eswar", 50000, 5);
		m.displayBonus();
		
		Developer d=new Developer("Evika", 35000, "Java");
		m.displayBonus();
		
		
		

	}

}
