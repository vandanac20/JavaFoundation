package com.dev.librarysystem;

public class TestLibrary {

	public static void main(String[] args) {
		Book b= new Book("Java", "Tom", 342);
		b.displayInfo();
		
		EBook b1=new EBook("Java", "Tom", 342, 23);
		b1.download();
		
		PrintedBook pb= new PrintedBook("Java", "Tom", 342,"5J");
		pb.borrow();
		

	}

}
