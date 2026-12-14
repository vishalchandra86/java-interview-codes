package com.interviewcodes_practice;

import java.util.HashMap;

public class Get_non_repetative_character {

	public static char first_Non_Repeat(String s) {
		HashMap<Character,Integer> char_count=new HashMap<>();
		
		for(int i=0;i<s.length();i++) {
			char c=s.charAt(i);
			if(char_count.containsKey(c)) {
				char_count.put(c, char_count.get(c)+1);
				
			}else {
				char_count.put(c, 1);
			}
		}
		for(int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);
			if(char_count.get(c)== 1)
			return c;
			}
			return '_';
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//create method
		System.out.println(first_Non_Repeat("GeeksForGeeks"));
		
		
	}

}
