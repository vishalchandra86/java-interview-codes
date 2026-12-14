package com.practice.demo;

public class ConstructorDemo {

	public ConstructorDemo() {         //constructor created explicitly
		System.out.println(" i am in constructor non parametrized constructor");
	}
	
	public ConstructorDemo(int a,int b) {
		System.out.println("i am in parametrized constructor");
	}
	public ConstructorDemo(String c) {
		System.out.print(c);
		System.out.println("\t"+"present in string constructor");
	}
	
	public void getdata() {
		System.out.println("i am inside method");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
ConstructorDemo cd= new ConstructorDemo();
ConstructorDemo cd1= new ConstructorDemo(5,8);
ConstructorDemo cd2= new ConstructorDemo("vikram");
	}

}
