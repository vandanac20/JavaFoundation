package com.dev.collections;

import java.util.Stack;

public class StackDemo {

	public static void main(String[] args) {
		Stack<Integer> l=new Stack<>();
		l.add(12);
		l.add(22);
		l.add(19);
		l.add(10);
		System.out.println(l);
		l.push(100);
		System.out.println(l);
		
		l.peek();
		System.out.println(l);
		
		l.pop();
		System.out.println(l);
		
		boolean empty=l.empty();
		System.out.println(empty);
		
		int search=l.search(12);
		System.out.println(search);
		l.clear();
		System.out.println(l);
	}

}
