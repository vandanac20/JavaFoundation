package com.dev.collections;

import java.util.ArrayDeque;

public class ArrayDequeDemo {

	public static void main(String[] args) {
		ArrayDeque<Integer>a = new ArrayDeque<>();
		a.add(100);
		a.add(200);
		a.add(300);
		
		System.out.println(a);
		a.remove();
		System.out.println(a);
		
		a.addLast(400);
		a.addFirst(1000);
		System.out.println(a);

	}

}
