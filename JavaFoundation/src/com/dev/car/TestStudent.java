package com.dev.car;

public class TestStudent {

	public static void main(String[] args) {
		Student s1 = new Student("Vandana", 101, "AI&DS");
        Student s2 = new Student("Eswar", 102, "CS");
        Student s3 = new Student("Vandana", 101, "AI&DS");

        System.out.println(s1);  // Readable format
        System.out.println("HashCode of s1: " + s1.hashCode());  // Based on studentId
        System.out.println("HashCode of s2: " + s2.hashCode());
        System.out.println("HashCode of s3: " + s3.hashCode());
        System.out.println("s1 equals s3? " + s1.equals(s3));  // true
        System.out.println("s1 equals s2? " + s1.equals(s2));  // false
	}

}
