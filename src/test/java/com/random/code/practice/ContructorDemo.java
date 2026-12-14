package com.random.code.practice;

public class ContructorDemo {

	String model;
	
	public ContructorDemo(String model) {
		this.model=model;
		
	}
	
	public void display() {
		System.out.println("model of constructor :"+ model);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ContructorDemo cd= new ContructorDemo("Tesla");
		
cd.display();
	}

}
