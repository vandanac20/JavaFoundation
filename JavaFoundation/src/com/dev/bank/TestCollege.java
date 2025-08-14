package com.dev.bank;

public class TestCollege {
	
	public static void main(String[] args) {
		College col=new College();
		col.viewDetails();
		
		College col1=new College("Van");
		col1.viewDetails();
		
		College col2=new College("Van",20);
		col2.viewDetails();
		
		College col3=new College("Van",20,"AI&DS");
		col3.viewDetails();
		


	}

}
