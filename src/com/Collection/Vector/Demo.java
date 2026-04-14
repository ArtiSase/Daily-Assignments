package com.Collection.Vector;

import java.util.Vector;

public class Demo {
	
public static void main(String[] args) {
		
		Vector<Integer> v =new Vector<Integer>();
		v.add(57);
		v.add(34);
		v.add(78);
		v.add(90);
		v.add(null);
		v.add(null);
		
		System.out.println(v);
		System.out.println(v.get(0));
	}


}

//output
//[57, 34, 78, 90, null, null]
//57
