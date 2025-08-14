package com.dev.encapsulation;

public class Employee {
	private int empId;
	private String empName;
	private String designation;
	private double salary;
	private String companyName = "Deloitte";
	private int age;
	
	public int getEmpId() {
		return empId;
	}
	
	public int setEmpId(int empId) {
		return empId;
	}
	
	public void getEmpId(int empId) {
		this.empId=empId;
	}
	
	public String getEmpName() {
		return empName;
	}
	
	public void getEmpName(String empName) {
		this.empName=empName;
	}
	
	public String getDesignation() {
		return designation;
	}
	
	public void setDesignation(String designation) {
		this.designation=designation;
	}
	
	public double getSalary() {
		return salary;
	}
	
	public void setSalary(double salary) {
		this.salary=salary;
	}
	
	public String getCompanyName() {
		return companyName;
	}
	
	public void setCompanyName(String companyName) {
		this.companyName=companyName;
	}
	
	public void setAge(int age) {
		if(age>=20 && age<=60) {
			this.age=age;
		}else {
			System.out.println("Incorrect age");
		}
	}
	
	public int getAge() {
		return age;
	}
	
	public double bonus() {
		if (salary <500000) {
			return this.salary *0.02;
		}else if((salary > 500000) && (salary<800000)) {
			return this.salary *0.05;
		}else {
			return this.salary *0.06;
		}
		
	}
	
	public void viewDetails() {
		System.out.println("EmployeeId: " + empId + 
				"Employee Name: " + empName + "Designation: "
				+ designation+ " Salary: " + salary + 
				"Company name: " + companyName + "Age: " +age);
	}

	public static void main(String[] args) {
		

	}

}
