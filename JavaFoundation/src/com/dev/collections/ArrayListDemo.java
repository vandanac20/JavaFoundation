package com.dev.collections;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListDemo {

	public static void main(String[] args) {
		ArrayList<Integer> al=new ArrayList<>();
		ArrayList<Integer> al1=new ArrayList<>();
		al.add(10);
		al.add(20);
		al.add(30);
		al.add(40);
		al.add(50);
		System.out.println(al.size());
		
		al.add(100);
		al.add(200);
		al.add(300);
		al.add(400);
		al.add(500);
		System.out.println(al.size());
		
		System.out.println(al.indexOf(100));
		
		System.out.println(al.isEmpty());
		System.out.println(al1.isEmpty());
		
		al.add(3,1000);
		System.out.println(al.size());
		System.out.println(al);
		
		al.remove(3);
		System.out.println(al);
		
		for(int i: al) {
			System.out.println(i);
		}
		
		System.out.println("**************************");
		
		//using iterator --> Iterable interface
		
		Iterator<Integer> iterator= al.iterator();
		while(iterator.hasNext()){
			System.out.println(iterator.next());
			
		}
		System.out.println("**************************");
		
		ArrayList<String> al2=new ArrayList<>();
		al2.add("A");
		al2.add("B");
		al2.add("C");
		al2.add("D");
		al2.add("E");
		System.out.println(al2.size());
		System.out.println("**************************");
		
		al2.add(3,"V");
		System.out.println(al2.size());
		System.out.println(al2);
		System.out.println("**************************");
		
		al2.remove(3);
		System.out.println(al2);
		System.out.println("**************************");
		
		for(String i: al2) {
			System.out.println(i);
		}
		
	}

}
