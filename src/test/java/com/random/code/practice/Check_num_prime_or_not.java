package com.random.code.practice;

import java.util.Scanner;

public class Check_num_prime_or_not {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc= new Scanner(System.in);
System.out.println("Enter the Number  ");

int num=sc.nextInt();

try {
	//boolean isprime=true;
	
	
	if(num%2==0) {
		System.out.println(num +" "+ "number is  not prime");
	}else {
		System.out.println(  num +" "+ "number is  prime");
	}
}catch(ArithmeticException e){
	System.out.println("Caught Exception :" +e);
	
}

	}

}
