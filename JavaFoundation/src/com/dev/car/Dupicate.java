package com.dev.car;


public class Dupicate {

	public static void main(String[] args) {
		        String sentence = "I can can I do this Do do this do do this this";
		        String[] words = sentence.split(" ");

		        String result = "";

		        for (int i = 0; i < words.length; i++) {
		            boolean found = false;

		            for (int j = 0; j < i; j++) {
		                if (words[i].equalsIgnoreCase(words[j])) {
		                    found = true; 
		                    break;
		                }
		            }

		            if (!found) {
		                result += words[i] + " ";
		            }
		        }

		        System.out.println(result.trim()); 
	}

}
