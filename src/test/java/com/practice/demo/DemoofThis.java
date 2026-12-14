package com.practice.demo;

public class DemoofThis {

	int a=2;
	
	public void getdata() {
		int a=3;
		System.out.println("value present in method"+a);
		System.out.println("value present outside the method"+this.a);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
DemoofThis dot=new DemoofThis();
dot.getdata();
	}

}
