package com.random.code.practice;

public class PalindromeCheck {
	
	public static boolean isPalindrome(int num) {
		String isoriginal= String.valueOf(num);
		String reversed= new StringBuilder(isoriginal).reverse().toString();
		return isoriginal.equals(reversed);
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int number=121;

System.out.println(isPalindrome(number));

	}

}
