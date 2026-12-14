package com.practice.demo;

public class ChildSuperDemo extends ParentSuperDemo {

	String name="qaclickacademy";
	
	public ChildSuperDemo() {
		
		super();
		System.out.println("present in child class constructor");
	}
	
	public void getstringdata() {
		System.out.println("calling parent class variable:"+super.name);
		System.out.println("calling local class variable"+name);
	}
	public void getdata() {
		super.getdata();
		System.out.println("i am present in child class method");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ChildSuperDemo csd= new ChildSuperDemo();
		csd.getstringdata();
		csd.getdata();
	}

}
