package com.Collection.ArrayList.linkedlist;

import java.util.LinkedList;

public class Demo {
	
	public static void main(String[] args) {
		
		LinkedList<Integer> list =new LinkedList<Integer>();
		list.add(57);
		list.add(34);
		list.add(78);
		list.add(90);
		list.add(null);
		list.add(null);
		
		System.out.println(list);
		System.out.println(list.get(0));
	}

}

//output
//[57, 34, 78, 90, null, null]
//57

