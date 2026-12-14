package com.random.code.practice;

import java.util.HashSet;
import java.util.Set;

public class Common_between_Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr1= {1,2,3,4,5};
		int[] arr2= {4,5,6,7,8};
		
		//define set for getting common between array
		Set<Integer> set1= new HashSet<Integer>();
		for(int num:arr1) {
			set1.add(num);
		}
		Set<Integer> cmn= new HashSet<Integer>();
		for(int num:arr2) {
			if(set1.contains(num)) {
				cmn.add(num);
			}
		}
		System.out.println("common element :" +cmn);
	}

}
