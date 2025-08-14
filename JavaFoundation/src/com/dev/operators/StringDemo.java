package com.dev.operators;

public class StringDemo {

	public static void main(String[] args) {
		// Creating new String objects
        String str1 = new String("Hello");
        String str2 = new String("Welcome to Deloitte");

        // Accessing character at index 3 of str2
        char charAt = str2.charAt(3);
        System.out.println("Character at index 3 in str2: " + charAt); // Output: 'c'

        // Comparing str1 and str2 lexicographically
        int compareTo = str1.compareTo(str2);
        System.out.println("Comparison result: " + compareTo);

        // Concatenating str1 to str2 and reassigning to str2
        str2 = str2.concat(str1);
        System.out.println("Concatenated string: " + str2);

        // Extracting substring from index 10 to end
        String substring = str2.substring(10);
        System.out.println("Substring from index 10: " + substring);

        // Extracting substring from index 5 to 11
        System.out.println("Substring from index 5 to 11: " + str2.substring(5, 11));

        // Trimming whitespace using strip methods
        String str4 = "   Deloitte   ";
        System.out.println("Original with spaces: '" + str4 + "'");
        System.out.println("strip(): '" + str4.strip() + "'");
        System.out.println("stripLeading(): '" + str4.stripLeading() + "'");
        System.out.println("stripTrailing(): '" + str4.stripTrailing() + "'");
        
        System.out.println(str1.toUpperCase());
        System.out.println(str1.toLowerCase());
        
        String s="Deloitte";
        String s1= new String("Deloitte");
        
        System.out.println(s==s1);
        System.out.println(s.equals(s1));
        System.out.println(s.equalsIgnoreCase(s1));
        System.out.println("***********************************");
        
       

	}

}
