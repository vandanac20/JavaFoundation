package com.dev.collections;

import java.util.Iterator;
import java.util.LinkedList;

import com.dev.classandobjext.Employee;

public class LinkedlistDemo {

	public static void main(String[] args) {
		LinkedList<Integer> l=new LinkedList<>();
		l.add(12);
		l.add(22);
		l.add(19);
		l.add(10);
		System.out.println(l);
		System.out.println(l.size());
		System.out.println("****************");
		
		l.add(3,100);
		System.out.println(l);
		System.out.println(l.size());
		System.out.println("****************");
		
		l.addFirst(200);
		l.addLast(1000);
		System.out.println(l);
		System.out.println(l.size());
		System.out.println("****************");
		
		l.removeFirst();
		l.removeLast();
		System.out.println(l);
		System.out.println(l.size());
		System.out.println("****************");
		
		Iterator<Integer> iterator=l.iterator();
		while(iterator.hasNext()) {
			System.out.println(iterator.next());
		}
		System.out.println("****************");
		
		LinkedList l1=new LinkedList<>();
		l1.add(01);
		l1.add("Vandana");
		l1.add(22);
		l1.add(30000.0);
		System.out.println(l1);
		
		System.out.println("****************");
		
		Iterator<Employee> iterator1=l1.iterator();
		while(iterator1.hasNext()) {
			System.out.println(iterator1.next());
		}
	}

}
