package com.arrayListMethods;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class ArrMethods {
	
	public static void main(String[] args) {
		
		ArrayList<String> names =new ArrayList<String>();
		names.add("Arti");
		names.add("Rahul");
		names.add("Sagar");
		names.add("Ram");
		names.add("Pooja");
		names.add("Rutuja");
		names.add("Arti");
		
		
		//give the index it will return data.
		System.out.println(names.get(0));
		
		//exception
		//System.out.println(names.get(11));
		
		//count total elements in arraylist
		System.out.println(names.size());
		
		//cheak elements is present or not and return boolean value.
		System.out.println(names.contains("Ram"));
		
		
		//give index
		System.out.println(names.indexOf("Ram"));
		
		//last index
		System.out.println(names.lastIndexOf("Arti"));
		
		//remove
		System.out.println(names.remove(0));
		System.out.println(names);
		
		//remove all list
		names.clear();
		System.out.println(names);

		//cheak list is empty or not
		//System.out.println(names.isEmpty());
		
		//set new value
		System.out.println(names.set(0, "Vaishnavi"));
		System.out.println(names);
		
	   //list reversed
		System.out.println(names.reversed());
		
		//iterator()
		Iterator<String> s=names.iterator();
		while(s.hasNext())
		{
			System.out.println(s.next());
		}
		
		System.out.println("===================================");
		
		
		
		//iterate collection using listIterator.
		
		
		ListIterator<String> l=names.listIterator();
		while(l.hasNext())
		{
			System.out.println(l.next());
		}
		
		System.out.println("===================================");
		
		

		
	}

	
}
