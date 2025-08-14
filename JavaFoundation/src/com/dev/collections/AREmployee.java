package com.dev.collections;

import java.util.ArrayList;

import com.dev.classandobjext.Employee;

public class AREmployee {

	public static void main(String[] args) {
		ArrayList arrlist=new ArrayList();
		arrlist.add(10);
		arrlist.add("Vandana");
		arrlist.add(true);
		arrlist.add(23.45);
		arrlist.add('F');
		
		System.out.println(arrlist);
		
		ArrayList<Employee> arrEmp= new ArrayList();
		
		//Employee emp1=new Employee (111,"Eswar",23,500000.0);
		//arrEmp.add(emp1);
		
		System.out.println(arrEmp);
		

	}

}
