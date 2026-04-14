package com.Collection.ArrayList;

import java.util.ArrayList;

public class Demo2 {
	
	public static void main(String[] args) {
		
        ArrayList<Integer> al=new ArrayList();
		
		al.add(0,100);
		al.add(1,20);
		al.add(2,null);
		al.add(3,100);
		al.add(4,null);
		al.add(5,31);
		
		
		System.out.println(al);
	}

}

//output
//[100, 20, null, 100, null, 31]


