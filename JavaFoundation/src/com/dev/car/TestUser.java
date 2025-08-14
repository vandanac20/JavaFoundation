package com.dev.car;

public class TestUser {

	public static void main(String[] args) {
		 User u1 = new User("Vandana C", "vandana@example.com", "Pass@123");
	        User u2 = new User("Vandana C", "vandana@example.com", "Pass@123");

	        if (u1.equals(u2)) {
	            System.out.println("Users are equal.");
	        } else {
	            System.out.println("Users are not equal.");
	        }

	        if (u1.isValidUser()) {
	            System.out.println("User 1 is valid: " + u1);
	        }
	}

}
