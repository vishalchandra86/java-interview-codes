package com.practice.demo;

public class MultidimensionalArray {

//	2 4 5   ---print  this in two dimensional array
//	3 4 7
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
int a[][]=new int[2][3];
///For 1st row
a[0][0]=2;
a[0][1]=4;
a[0][2]=5;
///For 2nd row
a[1][0]=3;
a[1][1]=4;
a[1][2]=7;

for(int i=0;i<2;i++) {
	for(int j=0;j<3;j++) {
		System.out.print(a[i][j]);
	}
}


	}

}
