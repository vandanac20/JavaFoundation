package com.dev.operators;

import java.util.Scanner;

public class Operators {
	
	public static void main(String[] args) {
		// artimentic
		System.out.println(10%2);
		System.out.println(10/2);
		
		// assignment
		int i=10;
		System.out.println(i+=4);
		System.out.println(i-=4);
		System.out.println(i*=4);
		System.out.println(i/=4);
		System.out.println(i%=4);
		
		//relational
		Scanner scanner =new Scanner(System.in);
		
		
		  int n1= scanner.nextInt(); int n2 = scanner.nextInt(); int n3 =
		  scanner.nextInt();
		  
		  if((n1>n2) && (n1>n3)) { System.out.println(n1); }else if((n2>n1)&&(n2>n3)){
		  System.out.println(n2); }else{ System.out.println(n3);
		  
		  }
		 
		
		// bitwise
		
		int a =15; //1111
		System.out.println(a>>2);//1111 --> 0011 --> 3
		
		//unary
		int b=10;
		System.out.println(-b);
		System.out.println(b++);
		System.out.println(++b);
		System.out.println(--b);
		
		int x=7;
		int res = x+++-x++-x--;//--x+x---x+--x;
		System.out.println(x);
		System.out.println(res);

	}
	
	

}
