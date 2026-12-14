package com.interviewcodes_practice;

class Base{
	public  void show() {
		System.out.println("base show() method is called");
	}
}
 class Derived extends Base{
	 public void show() {
		 System.out.println("Derived show() method is called");
	 }
 }
public class Main {
    public static void main(String[] args) {
  
    	Base b= new Derived();
    	b.show();
    }
}
