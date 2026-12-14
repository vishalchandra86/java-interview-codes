package com.interviewcodes_practice;

public class ArraySearch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int[] arr= {10,20,30};
int key =20;
boolean found=false;

for(int i=0;i<arr.length;i++) {
	if(arr[i]==key) {
		found =true;
		break;
		
	}
}
System.out.println(found?"found ":"not found");
	}

}
