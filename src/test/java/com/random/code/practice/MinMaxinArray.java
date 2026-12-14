package com.random.code.practice;

public class MinMaxinArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] numbers= {25,2,19,12,5,8,20,23};
		
		int smallest =numbers[0];
		int highest=numbers[0];
		
		for(int i=1;i<numbers.length;i++) {
			if(numbers[i]<smallest) {
				smallest=numbers[i];
			}
			if(numbers[i]>highest) {
				highest=numbers[i];
				
			}
			
		}
		System.out.println("smallest number in array :" +smallest);
		System.out.println("Highest number in array : "+ highest);
	}

}
