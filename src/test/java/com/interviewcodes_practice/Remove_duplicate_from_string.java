package com.interviewcodes_practice;

import java.util.Scanner;

public class Remove_duplicate_from_string {

	public static String removeduplicatechar(String str) {
		String result="";
		
		for(int i=0;i<str.length();i++) {
			int count=0;
			if(str.charAt(i)!=' ') {
				for(int j=i+1;j<str.length();j++) {
					if(str.charAt(i)==str.charAt(j) &&(i!=j)) {
						count++;
						
					}
				}
				if(count==0) {
					result+=str.charAt(i);
				}
			}
		}
		return result;
		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter String :");
		String str=sc.next();
		System.out.println("duplicate character from string :" +removeduplicatechar(str));
		sc.close();
	}

}
