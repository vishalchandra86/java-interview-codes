package com.random.code.practice;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

public class Setinterfacedemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Set<String> hs= new LinkedHashSet<String>();
hs.add("hello");
hs.add("its");
hs.add("me");
hs.add("me");
hs.add("kis");
hs.add("will");
System.out.println(hs);
hs.remove("me");
System.out.println("after removing the set element" +hs);
for(String name:hs) {
	System.out.println(name);
}
Iterator<String> itr=hs.iterator();
while(itr.hasNext()) {
	System.out.println(itr.next());
}


	}

}
