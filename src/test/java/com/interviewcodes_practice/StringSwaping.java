package com.interviewcodes_practice;

public class StringSwaping {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//string swaping
		
		String originalstring="Ramesh Kumar";
		//split the string first
		String[] parts=originalstring.split(" ");
		
		//check string has two part or not
		//if(parts.length==2) {
			String swapedstring= parts[1]+" "+parts[0];
			System.out.println("swapped string :" +swapedstring);
		}
		//else {
	//		System.out.println("invalid string");
		//}
	}

//}
