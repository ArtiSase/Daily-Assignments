package com.Collection.Stack;

import java.util.Stack;

public class StackClass {
	
public static void main(String[] args) {
		
		Stack<Integer> s =new Stack<Integer>();
		s.add(57);
		s.add(34);
		s.add(78);
		s.add(90);
		s.add(null);
		s.add(null);
		
		
		//all methods same as arraylist
		System.out.println(s);
		System.out.println(s.peek());
		
		System.out.println(s.pop());
	}


}

//output
//[57, 34, 78, 90, null, null]
//null
//null
