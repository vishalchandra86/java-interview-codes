package com.random.code.practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ElementCheckerinCollection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<String>fruits= new ArrayList<String>();
		fruits.add("Apple");
		fruits.add("Banana");
		fruits.add("litchi");
		fruits.add("pineapple");
		fruits.add("guava");
				
				
		System.out.println("original item :" +fruits);
		//now converting arraylist into list
		Collections.reverse(fruits);
		System.out.println("reverse list :"+fruits);
		
		
		
		
	}

}
