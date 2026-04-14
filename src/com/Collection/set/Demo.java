package com.Collection.set;

import java.util.HashSet;

public class Demo {
	
		
		public static void main(String[] args) {
			
			
				HashSet<Integer> s =new HashSet<Integer>();
				s.add(57);
				s.add(34);
				s.add(78);
				s.add(90);
				s.add(null);
				
				System.out.println(s);
				
		}

	}

	//output
	//[null,34, 57, 90, 78]



