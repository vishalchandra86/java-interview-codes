package com.interviewcodes_practice;

import java.util.Scanner;

public class Firstnonrepeatedcar {

	//create method for non repeated character
	public static String firstnonrepeatingchar(String str) {
		String result="";
		
		for(int i=0;i<str.length();i++) {
			int count =0;
			if(str.charAt(i)!=0) {
				for(int j=0;j<str.length();j++) {
					if(str.charAt(i)==str.charAt(j)&& i!=j) {
						count++;
						break;
						
					}
				}
				if(count==0) {
					result+=str.charAt(i);
					break;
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

System.out.println("first non repeated string character "+firstnonrepeatingchar(str));
sc.close();

	}

}
