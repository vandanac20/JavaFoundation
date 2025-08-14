package com.dev.arrays;

public class TwoDimensionalArray {

	public static void main(String[] args) {
		int arr[][]= new int[3][2];
		
		arr[0][0]= 100;
		arr[1][0]= 20;
		arr[2][0]= 30;
		
		arr[0][1]= 10;
		arr[1][1]= 200;
		arr[2][1]= 300;
		
		System.out.println(arr.length);  // no of rows
		System.out.println(arr[0].length); // no of columns
		
		for (int i=0; i<arr.length; i++) {
			for(int j=0; j<arr[i].length;j++) {
				System.out.println(arr[i][j]);
			}
		}
		
		String[][] books = {
		        {"Fiction", "The Great Gatsby"},
		        {"Non-Fiction", "Sapiens"},
		        {"Science", "A Brief History of Time"}
		    };
		
		for (int i=0; i<books.length; i++) {
			for(int j=0; j<books[i].length;j++) {
				System.out.println(books[i][j]+ " ");
			}
			System.out.println();
		}
		
		
		
		// Associative array
		
		Object objarr[][]= new Object[5][1];
		
		objarr[0][0]= "Kim";
		objarr[1][0]= 111;
		objarr[2][0]= 334.56;
		objarr[3][0]= 'M';
		objarr[4][0]= true;
		
		for (int i=0; i<objarr.length; i++) {
			for(int j=0; j<objarr[i].length; j++) {
				System.out.println(objarr[i][j]);
			}
		}
		
		
		
	}

}
