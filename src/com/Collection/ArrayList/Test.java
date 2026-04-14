package com.Collection.ArrayList;

import java.util.ArrayList;

public class Test {
	
public static void main(String[] args) {
		
		ArrayList<Object> al=new ArrayList<Object>();
		
		al.add(10);
		al.add("Ram");
		al.add('A');
		al.add(23456789176876l);
		al.add(-127);
		al.add(134.09f);
		al.add(true);
		
		System.out.println(al);
	}

}


//output
//[10, Ram, A, 23456789176876, -127, 134.09, true]




