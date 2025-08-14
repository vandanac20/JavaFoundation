package com.dev.arrays;

import java.util.Arrays;

public class SingleDimensionArray {

	public static void main(String[] args) {
		int arr[]=new int[4];
		
		arr[0]= 100;
		arr[1]= 200;
		arr[2]= 300;
		arr[3]= 400;
		// arr[4]= 500; array out of bound error
		System.out.println(arr.length);
		
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
			
		}
		
		// array for string assign some straing values
		// used advanced for loop to print values
		
		String str[]= {"Carri","Nick","Adam","Bob"};
		System.out.println("Length of String is :" + str.length);
		
		for(String s : str) {
			System.out.println(s);
		}
		
		Arrays.sort(str);
		for(String s : str) {
			System.out.println(s);
		}
		
	}

}
