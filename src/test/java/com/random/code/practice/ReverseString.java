package com.random.code.practice;

public class ReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s1="Rahul Shetty";
		
	char[] reversestr=s1.toCharArray();
	for(int i=reversestr.length-1;i>=0;i--) {
		System.out.print(reversestr[i]);
	}
	}

}
