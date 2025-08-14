package com.dev.collections;

import java.util.Arrays;

public class ArrayD {

	public static void main(String[] args) {

		int[] array= {1,2,3,4,5,6,8,87};
		int[] array1= {13,42,3,14,52,36,8,87};
		
		boolean equals= Arrays.equals(array, array1);
		System.out.println(equals);
		
		Arrays.sort(array1);
		for(int i:array1) {
			System.out.println(i);
		}

		int[] copyArray= Arrays.copyOf(array1, array1.length);
		 for (int i: copyArray) {
			 System.out.println(i);
		 }


	}

}
