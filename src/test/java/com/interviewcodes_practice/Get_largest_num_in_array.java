package com.interviewcodes_practice;

public class Get_largest_num_in_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int[] arr= {4,25,3,6,7,8,9,2,3,10};
int largest=arr[0];

for(int num:arr) {
	if(num>largest) {
		largest=num;
	}
}
System.out.println("largest number in array:"+largest);
	}

}
