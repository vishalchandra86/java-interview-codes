package com.random.code.practice;

import java.util.Scanner;

public class Sum_of_Digit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc = new Scanner(System.in);
System.out.println("Enter the number");
 int num=sc.nextInt();
 int sum=0;
 
 while(num!=0) {
	 int digit =num%10;
	 sum+=digit;
	 num  /=10;
	 
 }
 System.out.println("sum of digit :" +sum);

	}

}
