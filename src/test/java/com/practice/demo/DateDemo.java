package com.practice.demo;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DateDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Date d= new Date();
		System.out.println("Date is: "+d.toString());
		SimpleDateFormat sdf= new SimpleDateFormat();
		System.out.println("New Date format is :"+sdf.format(d));
		
		SimpleDateFormat sd= new SimpleDateFormat("M/d/yyy hh:mm:ss");
		System.out.println(sdf.format(d));
		System.out.println(sd.format(d));
	}

}
