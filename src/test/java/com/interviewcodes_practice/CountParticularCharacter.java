package com.interviewcodes_practice;

public class CountParticularCharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String sentence= "Welcome to learn java programming";
		char target_string = 'e';
		
		int count=0;
		for(int i=0;i<sentence.length();i++) {
			if(sentence.charAt(i)==target_string) {
				count++;
				
			}
		}
		System.out.println("occurance of target string character e= " +count);
	}
 
}
