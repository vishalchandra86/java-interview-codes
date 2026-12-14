package com.interviewcodes_practice;

import java.util.HashSet;
import java.util.Set;

public class SetInterface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Set<Integer> set1 = new HashSet<>();
set1.add(1);
set1.add(2);
set1.add(5);
System.out.println("set1"+"\t"+set1);
Set<Integer>set2= new HashSet<>();
set2.add(3);
set2.add(4);
set2.add(3);

System.out.println("set2"+"\t"+set2);
set2.addAll(set1);

System.out.println("union of set 1 and set2" +set2);

	}

}
