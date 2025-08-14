package com.dev.loops;

public class LoopingStructure {

	public static void main(String[] args) {
		for(int i=0;i<=10;i++) {
			System.out.print(i + " ");
		}System.out.println();
		
		
		int flag= 4;
		while(flag >5) {
			System.out.println("greater");
		}
		
		
		int i=2;
		do {
			System.out.println("high");
		}while(i >5);
		
		
		switch(i) {
		case 1:System.out.println("number1");
		break;
		case 2:System.out.println("number2");
		break;
		default: System.out.println("default");
		}

		
		//conditional
		int a=10;
		int b=20;
		int c=16;
		String res=(a>100)? "Pass":"Fail";
		System.out.println(res);
		
		String result= (a>b) ? 
				(a>c? "a is larger" : "c is larger") : 
					(b>c ? "b is larger":"c is larger");
		System.out.println(result);
		
	}

}
