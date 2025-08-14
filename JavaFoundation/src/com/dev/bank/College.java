package com.dev.bank;

public class College {
	private int age;
    private String Name;
    private String Major;

    // Default constructor
    public College() {
         // Chaining to the main constructor
    }

    // Constructor with name only
    public College(String Name) {
    	this.Name = Name; // Chaining to the main constructor
    }

    // Constructor with name and deposit
    public College(String Name, int age) {
        this(Name);
        this.age = age;
    }
    
    public College(String Name, int age, String Major) {
        this(Name,age);
        this.Major = Major;
    }

    public void viewDetails() {
        System.out.println(Name  + " " +age+" " +Major);
    }

}
