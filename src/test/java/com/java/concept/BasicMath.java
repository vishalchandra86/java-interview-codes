package com.java.concept;

public class BasicMath {
	
	public int addition(int a,int b) {
		return a+b;
	}
	
	public int substraction(int c,int d) {
		return c-d;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		BasicMath bm=new BasicMath();
		int add_result=bm.addition(34, 6);
		System.out.println("Addition of number is :"+add_result);
		
		int sub_result=bm.substraction(20, 12);
		System.out.println("substraction of two number is :"+sub_result);
	}

}
