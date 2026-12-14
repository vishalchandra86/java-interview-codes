package com.random.code.practice;

import java.util.Scanner;

public class Checking_leap_year {

	public static boolean isleapyear(int year) {
		 return (year % 4 == 0) && ((year % 100 != 0) || (year % 400 == 0));
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc= new Scanner(System.in);
System.out.println("Enter The Year");
int year=sc.nextInt();

if(isleapyear(year)) {
	System.out.println(year + " is a leap year");
}
else {
	System.out.println(year + "is not a leap year");
}

sc.close();
	}

}
