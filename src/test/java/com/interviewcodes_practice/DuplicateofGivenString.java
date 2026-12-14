package com.interviewcodes_practice;

import java.util.HashMap;
import java.util.Set;

public class DuplicateofGivenString {

	
	static void duplicatechars(String inputstring) {
		
		
		HashMap<Character, Integer> hm= new HashMap<Character, Integer>();
		char[] strArray=inputstring.toCharArray();
		for(char c:strArray) {
			if(hm.containsKey(c)) {
				hm.put(c, hm.get(c)+1);
			}else {
				hm.put(c, 1);
			}
		}
		
		//store key value in set and then get number of each duplicate character
		Set<Character> keys=hm.keySet();
		
		for(char c:strArray) {
			if(hm.get(c)>1) {
				System.out.println(c+"=="+hm.get(c));
			}
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
duplicatechars("rahulshettyacademy");
	}

}
