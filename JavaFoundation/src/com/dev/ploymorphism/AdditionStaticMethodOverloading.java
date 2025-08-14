package com.dev.ploymorphism;

public class AdditionStaticMethodOverloading {
		
		public static int add(int x,int y) {
			return x+y;
		}
		
		public static int add(int x,int y, int z) {
			return x+y+z;
		}
		
		public static double add(int x,double y) {
			return x+y;
		}
		
		public static String add(int x,String y) {
			return x+y;
		}
		
		public static String add(String x,int y) {
			return x+y;
		}

		public static void main(String[] args) {
			System.out.println(add(10,20));
			System.out.println(add(10,20.45));
			System.out.println(add("Hello",20));
			
			

		}

	}

