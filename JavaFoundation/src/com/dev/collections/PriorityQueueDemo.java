package com.dev.collections;

import java.util.PriorityQueue;

public class PriorityQueueDemo {

	public static void main(String[] args) {
		PriorityQueue<Integer> p=new PriorityQueue<>();
		p.add(100);
		p.add(200);
		p.add(300);
		
		System.out.println(p);
		p.offer(400);
		System.out.println(p);

	}

}
