package com.interviewcodes_practice;

class Cat{
	public  Cat() {
		System.out.println("meow....");
	}
	Cat(String name){
		System.out.println("name of cat is :"+name);
	}
}

public class ConstructorDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//new Cat("mili");

Cat c = new Cat("mili");
System.out.println("here...");
	}

}
