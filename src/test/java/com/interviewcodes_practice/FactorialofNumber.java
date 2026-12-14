package com.interviewcodes_practice;

import java.util.Scanner;

public class FactorialofNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int factorial =1;
Scanner sc= new Scanner(System.in);

System.out.println("Enter number for factorial");
int number=sc.nextInt();

//int number =5;
for(int i=1;i<number;i++) {
	factorial*=i;
	
}
System.out.println("factorial of number is :" +factorial);

	}

}
