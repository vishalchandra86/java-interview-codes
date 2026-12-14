package com.practice.demo;

import com.interfacepractice.demo.CentralTrafficSignal;

public class AustralianTraffic implements CentralTrafficSignal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CentralTrafficSignal at= new AustralianTraffic();

	at.greenGo();
	}

	@Override
	public void greenGo() {
		// TODO Auto-generated method stub
	System.out.println("green Go implemention");	
	}

	@Override
	public void redStop() {
		// TODO Auto-generated method stub
		System.out.println("red stop implemention");
	}

	@Override
	public void yellowReady() {
		// TODO Auto-generated method stub
		System.out.println("yellow reay implemention");
		
	}

	
}
