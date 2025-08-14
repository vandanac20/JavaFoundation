package com.dev.librarysystem;

class Book {
	private String title; 
	private String author;
	private int isbn;
	
	public Book(String title, String author, int isbn) {
		this.title=title;
		this.author=author;
		this.isbn=isbn;
		
	}
	
	public void displayInfo() {
		System.out.println(title +" "+ author +" " + isbn);
	}
	
}

class EBook extends Book{
	private double fieldSize;

	public EBook(String title, String author, int isbn,double fieldSize) {
		super(title, author, isbn);
		this.fieldSize= fieldSize;
		
	}
	
	public void download() {
		System.out.println("Downloading: "+fieldSize);
	}
	
}

class PrintedBook extends Book{
	private String shelfLocation;

	public PrintedBook(String title, String author, int isbn,String shelfLocation) {
		super(title, author, isbn);
		this.shelfLocation= shelfLocation;
		
	}
	
	public void borrow() {
		System.out.println("Borrow from :" +shelfLocation);
	}
	
}

public class Library {
	

}
