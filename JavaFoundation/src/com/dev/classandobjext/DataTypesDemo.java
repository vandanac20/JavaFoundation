package com.dev.classandobjext;

public class DataTypesDemo {
	static byte b=127;
	static short sh= 32767;
	static int i = 20000;
	static long l = 4000000;
	static float f = 23.4f;
	static double d = 455.67;
	static char c = 'A';
	static boolean b1 = true;
	byte bi =127;
	short s;
			

	public static void main(String[] args) {
		
		System.out.println(b);
		System.out.println(sh);
		System.out.println(i);
		System.out.println(l);
		System.out.println(f);
		System.out.println(d);
		System.out.println(c);
		System.out.println(b1);
		
		DataTypesDemo dtd= new DataTypesDemo();
		System.out.println(dtd.bi);
		System.out.println(dtd.s);

	}

}
