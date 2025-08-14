package com.dev.classandobjext;

public class Employee {
	// Instance variables
	//attributes
	int empId;
	String empName;
	

	


	// Mathod
	public void viewEmpDetails() {
		System.out.println(empId + ":" + empName);
	}
/*
	public static void main(String[] args) {
		Employee emp = new Employee();
		// setting values to class variables using refernce variables emp
		emp.empId=111;
		emp.empName="Kim Smith";
		System.out.println(emp.empId);
		System.out.println(emp.empName);
		emp.viewEmpDetails();
		
	}*/

}
