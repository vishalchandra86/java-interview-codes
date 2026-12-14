package com.interviewcodes_practice;

import java.util.Scanner;

public class Fibanocci_series {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc= new Scanner(System.in);
System.out.println("enter number");
int num=sc.nextInt();

int number=6;
 int first=0,second=1,next;
 System.out.println("the fibanocci series is ");
 for(int i=0;i<=number;i++) {
	 System.out.print(first + " " );
	 next= second + first;
	 first=second;
	 second=next;
		 
 }
 sc.close();

	}

}
