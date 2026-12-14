package com.interviewcodes_practice;

import java.util.HashMap;

public class CountNumberofCharacter {
	
	static void charactercount(String inputstring) {
		
		HashMap<Character, Integer> hm=new HashMap<Character, Integer>();
		char[] strArray=inputstring.toCharArray();
		
		for(char c:strArray) {
			if(hm.containsKey(c)) {
				hm.put(c, hm.get(c)+1);
			}
			else {
				hm.put(c, 1);
			}
		}
		System.out.println(hm);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
charactercount("rahulshettyacademy");
		
	}

}
