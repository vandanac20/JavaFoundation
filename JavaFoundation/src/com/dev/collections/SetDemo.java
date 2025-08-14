package com.dev.collections;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.TreeMap;
import java.util.TreeSet;

import com.dev.classandobjext.Employee;

public class SetDemo {

	public static void main(String[] args) {
		HashSet<Integer> h = new HashSet<>();
		h.add(100);
		h.add(200);
		h.add(100);
		h.add(300);
		System.out.println(h);
		
		HashSet<Employee> h1 = new HashSet<>();
		//Employee e=new Employee(111,"Vandana",22,30000.0);
		
		Iterator<Employee> iterator1=h1.iterator();
		while(iterator1.hasNext()) {
			System.out.println(iterator1.next());
		}
		
		System.out.println("**************");
		
		LinkedHashSet<Integer> lh = new LinkedHashSet<>();
		lh.add(100);
		lh.add(200);
		lh.add(100);
		lh.add(20);
		lh.add(300);
		System.out.println(lh);
		
		for(int i: lh) {
			System.out.println(i);
		}
		
		TreeSet<Integer> t = new TreeSet<>();
		t.add(100);
		t.add(200);
		t.add(100);
		t.add(20);
		t.add(300);
		System.out.println(t);
		
		for(int i: t) {
			System.out.println(i);
		}
		

	}

}
