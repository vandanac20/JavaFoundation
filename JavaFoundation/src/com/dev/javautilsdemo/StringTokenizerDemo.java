package com.dev.javautilsdemo;

import java.util.StringTokenizer;

public class StringTokenizerDemo {

	public static void main(String[] args) {
		
		String str="Welcome to Deloitte";
		StringTokenizer t= new StringTokenizer(str);
		System.out.println("Total no of tokens: "+t.countTokens());
		while(t.hasMoreTokens()) {
			System.out.println(t.nextToken());
		}
		
		System.out.println("*************");
		StringTokenizer t1= new StringTokenizer(str," ");
		System.out.println("Total no of tokens: "+t1.countTokens());
		while(t1.hasMoreTokens()) {
			System.out.println(t1.nextToken());
		}
		
		System.out.println("*************");
		StringTokenizer t2= new StringTokenizer(str,"e");
		System.out.println("Total no of tokens: "+t2.countTokens());
		while(t2.hasMoreTokens()) {
			System.out.println(t2.nextToken());
		}
		
		System.out.println("*************");
		StringTokenizer t3= new StringTokenizer(str,"e",true);
		System.out.println("Total no of tokens: "+t3.countTokens());
		while(t3.hasMoreTokens()) {
			System.out.println(t3.nextToken());
		}
		
	}

}
