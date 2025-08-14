package com.dev.classandobjext;

public class TestEmployee {

	public static void main(String[] args) {
		Employee emp =new Employee();
		emp.empId=222;
		emp.empName = "Stancy";
		emp.viewEmpDetails();
		
		Employee emp1 =new Employee();
		emp1.empId=333;
		emp1.empName = "Jones";
		emp1.viewEmpDetails();

	}

}
