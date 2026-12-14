package com.interviewcodes_practice;

public class CountNumberOfWords {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 String inputString = "Hello, this is a sample string to count words";
	        
	        // Split the string by whitespace then count the words
	        String[] words = inputString.split("\\s+");
	        
	        // Count the number of words
	        int wordCount = words.length;
	        System.out.println(wordCount);
	}

}
