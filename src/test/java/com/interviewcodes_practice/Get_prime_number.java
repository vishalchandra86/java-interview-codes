package com.interviewcodes_practice;

import java.util.Scanner;

public class Get_prime_number {
	
	public static boolean isprime(int num) {
		if(num<=1) {
			return false;
		}
		for(int i=2;i<num/2;i++) {
			if(num%i==0){
				return false;
			}
		}
		return true;
		}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc= new Scanner(System.in);
System.out.println("enter number");

int number= sc.nextInt();
if(isprime(number)) {
	System.out.println(number +" "+"is a prime number");
}else {
	System.out.println(number + " "+ "is not a prime number");
}
	}

}
