package com.random.code.practice;

import java.util.HashSet;

public class FindDuplicateinArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int[] numbers= {1,3,5,7,3,2,1,11,9};

HashSet<Integer> search_duplicate=new HashSet<Integer >();
System.out.println("Getting dupicate nummber in array");
for(int  num:numbers) {
	if(!search_duplicate.add(num)) {
		System.out.println(num);
	}
}
	}

}
