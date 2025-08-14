package com.dev.employeehierarchy;


class EmployeeD{
	private String Name;
	private double salary;
	
	public EmployeeD(String Name, double salary){
		this.Name=Name;
		this.setSalary(salary);
		
	}
	public double calculateBonus() {
		return getSalary()*0.10;
	}
	
	public void displayBonus() {
		System.out.println("bonus: ₹" + calculateBonus());
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
}

class Manager extends EmployeeD{
	private int teamSize;
	
	public Manager(String Name, double salary,int teamSize) {
		super(Name, salary);
		this.teamSize=teamSize;
		
	}
	@Override
   public double calculateBonus() {
        return getSalary() * 0.15;
    }
	
	
}

class Developer extends EmployeeD{
	
	private String programmingLanguage;

	public Developer(String Name, double salary, String programmingLanguage) {
		super(Name, salary);
		this.programmingLanguage=programmingLanguage;
	}
	
	@Override
	   public double calculateBonus() {
	        return getSalary() * 0.15;
	    }
	
}

public class Employee {

}
