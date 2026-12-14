package com.practice.demo;

public class ChildAmiratesAirline extends ParentAirCraft {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
ChildAmiratesAirline caa= new ChildAmiratesAirline();
caa.engine();
caa.safetyguideline();
caa.bodycolor();
	}

	@Override
	public void bodycolor() {
		// TODO Auto-generated method stub
		System.out.println("velvet line aircraft");
	}

}
