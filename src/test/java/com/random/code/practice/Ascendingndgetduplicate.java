package com.random.code.practice;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Ascendingndgetduplicate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int[] numbers= {4, 2, 7, 2, 9, 1, 4, 3};

//sorting in ascending order

Arrays.sort(numbers);

	System.out.println("sorted array :" +Arrays.toString(numbers));
	
	//getting duplicates
	Set<Integer> duplicate= new HashSet<>();
	for(int i=1;i<numbers.length;i++) {
		if(numbers[i]==numbers[i-1]) {
			duplicate.add(numbers[i]);
		}
	}
	//print the duplicate
	
	if(duplicate.isEmpty()) {
		System.out.println("no duplicate found");
	}else {
		System.out.println("founded duplicates :" +duplicate);
	}
	
	}

}
