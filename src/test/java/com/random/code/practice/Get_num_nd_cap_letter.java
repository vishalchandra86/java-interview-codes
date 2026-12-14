package com.random.code.practice;

public class Get_num_nd_cap_letter {

	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String input = "Hello123WorldXYZ";
		System.out.println("here the capital letter");
		for(char c:input.toCharArray()) {
			if(Character.isUpperCase(c)) {
				System.out.print(c +" ");
			}
		}
		System.out.println("containing number");
		for(char i:input.toCharArray()) {
			if(Character.isDigit(i)) {
				System.out.print(i +" ");
			}
		}
	}

}
