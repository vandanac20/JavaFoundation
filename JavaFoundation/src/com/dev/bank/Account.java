package com.dev.bank;

/*
 * A bank wants to create a system to manage customer accounts.
 * Each account can be created in different ways;
 * with no initial details(default account)
 * with just acc holder name
 * with acc holder name and initial deposit 
 */


public class Account {
    private int deposit;
    private String empName;

    // Default constructor
    public Account() {
        this("Unknown",0); // Chaining to the main constructor
    }

    // Constructor with name only
    public Account(String empName) {
        this(empName,0); // Chaining to the main constructor
    }

    // Constructor with name and deposit
    public Account(String empName, int deposit) {
        this.empName = empName;
        this.deposit = deposit;
    }

    public void viewDetails() {
        System.out.println("Account Holder: " + empName + ", Deposit: ₹" + deposit);
    }

    public static void main(String[] args) {
        
    }
}
