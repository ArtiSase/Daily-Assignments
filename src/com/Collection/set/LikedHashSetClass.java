package com.Collection.set;

import java.util.LinkedHashSet;

public class LikedHashSetClass {
	public static void main(String[] args) {
		
		
		LinkedHashSet<Integer> s =new LinkedHashSet<Integer>();
		s.add(57);
		s.add(34);
		s.add(78);
		s.add(90);
		s.add(null);
		s.add(null);
		
		
		System.out.println(s);
		

}
}

//output
//[57, 34, 78, 90, null]
