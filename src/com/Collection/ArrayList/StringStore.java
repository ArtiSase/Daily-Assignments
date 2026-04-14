package com.Collection.ArrayList;

import java.util.ArrayList;

public class StringStore {
	
	public static void main(String[] args) {
		
		ArrayList<String> al=new ArrayList<String>();
		
		al.add("Ram");
		al.add("Arti");
		al.add("Pooja");
		al.add("Rutuja");
		al.add(null);
		al.add("Thiyu");
		
		System.out.println(al);
		
		System.out.println(al.get(0));
		
		System.out.println(al.get(1).toUpperCase());
		
		System.out.println(al.get(2).length());
		
		
	}

}


//output
//[Ram, Arti, Pooja, Rutuja, null, Thiyu]
//Ram
//ARTI
//5

