package com.interviewcodes_practice;

public class Swapingwithoutusingthirdvariable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int a= 10;
int b= 20;

System.out.println("number before swaping");
System.out.println("a: "+a +"and"+ " b :" + b);

//create logic
a=a+b;
b=a-b;
a=a-b;
System.out.println("number after swaping");
System.out.println("a :" +a + " and" +" b :" +b);
	}

}
