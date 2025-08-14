package com.dev.encapsulation;

public class TestEmployee {

	public static void main(String[] args) {
		Employee emp=new Employee();
		emp.setEmpId(111);
		System.out.println(emp.getEmpId());
		
		emp.setAge(30);
		System.out.println(emp.getAge());
		
		emp.setSalary(emp.getSalary()+emp.getSalary()*0.1);
		emp.viewDetails();
		

	}

}
