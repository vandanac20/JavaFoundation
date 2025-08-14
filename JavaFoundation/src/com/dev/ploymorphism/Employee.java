package com.dev.ploymorphism;

import java.time.LocalDate;

public class Employee {
	private int empId;
	private String empName;
	private String designation;
	private double salary;
	private String companyName = "Deloitte";
	private int age;
	private LocalDate doj;
	
	public Employee() {
		empId=111;
	}
	
	public Employee(String empName) {
		this();
		this.empName=empName;
	}
	
	public Employee(String empName,String designation, double salary) {
		this(empName);
		this.designation=designation;
		this.salary=salary;
	}
	
	public Employee(int empId,String empName,String designation, double salary, int age) {
		this();
		this.designation=designation;
		this.salary=salary;
	}
	
	public void viewDetails() {
		System.out.println(empId + " " + empName + " "+ designation+ "  " + salary + 
				" " + companyName + " " +age +" "+ doj);
	}

	public static void main(String[] args) {
		

	}

}
