package com.dev.ploymorphism;

public class Addition {
	
	public int add(int x,int y) {
		return x+y;
	}
	
	public int add(int x,int y, int z) {
		return x+y+z;
	}
	
	public double add(int x,double y) {
		return x+y;
	}
	
	public String add(int x,String y) {
		return x+y;
	}
	
	public String add(String x,int y) {
		return x+y;
	}

	public static void main(String[] args) {
		Addition addition = new Addition();
		System.out.println(addition.add(10,20));
		System.out.println(addition.add(10,20.45));
		System.out.println(addition.add("Hello",20));
		
		

	}

}
