package com.dev.operators;

public class StringAct {

	public static void main(String[] args) {
		 String str="Welcome to Deloitte 2025 !!!";
		 
		 int upperCaseCount = 0;
		 int lowerCaseCount = 0;
		 int digitCount = 0;
		 int spaceCount = 0;
		 int specialCharCount = 0;
		 
		 for (int i = 0; i < str.length(); i++) {
	            char ch = str.charAt(i);

	            if (ch >= 'A' && ch <= 'Z') {
	            	upperCaseCount++;
	            } else if (ch >= 'a' && ch <= 'z') {
	            	lowerCaseCount++;
	            } else if (ch >= '0' && ch <= '9') {
	                digitCount++;
	            } else if (ch == ' ') {
	                spaceCount++;
	            } else {
	                specialCharCount++;
	            }
	        }

			/*
			 * for (char ch : str.toCharArray()) { if (Character.isUpperCase(ch)) {
			 * upperCaseCount++; } else if (Character.isLowerCase(ch)) { lowerCaseCount++; }
			 * else if (Character.isDigit(ch)) { digitCount++; } else if
			 * (Character.isWhitespace(ch)) { spaceCount++; } else { specialCharCount++; } }
			 */
		 System.out.println("Contains uppercase " + (upperCaseCount > 0));
		 System.out.println("Uppercase letters: " + upperCaseCount);
		 System.out.println("Lowercase letters: " + lowerCaseCount);
		 System.out.println("Digits: " + digitCount);
		 System.out.println("Spaces: " + spaceCount);
		 System.out.println("Special characters: " + specialCharCount);
	      

	}

}
