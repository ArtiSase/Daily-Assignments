package com.Collection.ArrayList;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class Iteate {
	public static void main(String[] args) {

	ArrayList<Object> al=new ArrayList<Object>();
	
	al.add(10);
	al.add("Ram");
	al.add('A');
	al.add(23456789176876l);
	al.add(-127);
	al.add(134.09f);
	al.add(true);
	
	//iterate collection using for loop.
	for(int i=0;i<al.size();i++)
	{
		System.out.println(al.get(i));
	}
	
	System.out.println("=================================");
	
	
	
	for(int i=0;i<al.size();i++)
	{
		if(al.get(i) instanceof Integer)
		{
			System.out.println(al.get(i));
		}
		
		else
		{
			System.out.println("String not match");
		}
	}
	
	System.out.println("==================================");
	
	
	//iterate collection using for each loop.
	for(Object obj :al)
	{
		System.out.println(obj);
	}
	
	
	System.out.println("==================================");
	
	
	
	//iterate collection using Iterator().
	
	Iterator<Object> itr=al.iterator();
	while(itr.hasNext())
	{
		System.out.println(itr.next());
	}
	
	System.out.println("===================================");
	
	
	
	//iterate collection using listIterator.
	
	
	ListIterator<Object> l=al.listIterator();
	while(l.hasNext())
	{
		System.out.println(l.next());
	}
	
	System.out.println("===================================");
	
	
	
	
	while(l.hasPrevious())
	{
		System.out.println(l.previous());
	}
	
	System.out.println("===================================");
	
	
} 

}

////output
//
//10
//Ram
//A
//23456789176876
//-127
//134.09
//true
//=================================
//10
//String not match
//String not match
//String not match
//-127
//String not match
//String not match
//==================================
//10
//Ram
//A
//23456789176876
//-127
//134.09
//true
//==================================
//10
//Ram
//A
//23456789176876
//-127
//134.09
//true
//===================================
//10
//Ram
//A
//23456789176876
//-127
//134.09
//true
//===================================
//true
//134.09
//-127
//23456789176876
//A
//Ram
//10
//===================================

