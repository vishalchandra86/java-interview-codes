package com.practice.demo;

public class ChildDemo  extends ParentDemo{
	
	public void engine() {
		System.out.println("engine get modified");
	}

	public void color() {
		System.out.println("color of engine is"+color);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
ChildDemo cd= new ChildDemo();
cd.engine();
cd.color();
cd.audiosystem();
cd.brake();
	}

}
