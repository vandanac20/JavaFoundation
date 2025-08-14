package com.dev.stringreferencedatatypes;

public class StringBufferAndBuilder {

	public static void main(String[] args) {
		StringBuffer strBuffer= new StringBuffer("Welcome");
		System.out.println(strBuffer.append("Deloitte"));
		
		StringBuilder strBuilder= new StringBuilder("Welcome");
		System.out.println(strBuilder.append("Deloitte"));

		System.out.println(strBuilder.reverse());
		
		
		//Wrapper class
		int i=10;
		Integer i2=new Integer(i);//AutoBoxing
		System.out.println(i2);
		
		String string=i2.toString();
		System.out.println(string);
		
		int intValue=i2.intValue();//unboxing
		System.out.println(intValue);
		
		int int1=Integer.parseInt("1234");
		System.out.println(int1);
		
		}

}
