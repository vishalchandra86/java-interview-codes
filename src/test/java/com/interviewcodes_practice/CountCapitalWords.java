package com.interviewcodes_practice;

public class CountCapitalWords {

	
	public static int getcapwords(String inputstring) {
		
		int counter =0;
		for(int i=0;i<inputstring.length();i++) {
			if(inputstring.charAt(i)>='A' && inputstring.charAt(i)<='Z') {
				counter++;
				
			}
		}
		return counter;
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//call method
		System.out.println("Number of capital wordds in sentence :"+getcapwords("Welcome To Java Learning Program"));
		
	}

}
