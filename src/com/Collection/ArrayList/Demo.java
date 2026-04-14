package com.Collection.ArrayList;

import java.util.ArrayList;

public class Demo {
	
	public static void main(String[] args) {
		
		ArrayList<Integer> al=new ArrayList();
		
		al.add(100);
		al.add(20);
		al.add(null);
		al.add(100);
		al.add(null);
		al.add(31);
		
		
		System.out.println(al);
		System.out.println(al.get(0));
	}

}

//output
//[100, 20, null, 100, null, 31]
//100

