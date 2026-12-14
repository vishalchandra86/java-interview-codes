package com.random.code.practice;

import java.util.LinkedList;
import java.util.Queue;

public class Queueinterfacedemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Queue<String> q= new LinkedList<String>();
q.add("hari");
q.offer("narayan");
q.add("mishra");

String e1=q.poll();
System.out.println(e1);

	}

}
