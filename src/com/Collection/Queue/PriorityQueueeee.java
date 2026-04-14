package com.Collection.Queue;

import java.util.Iterator;
import java.util.PriorityQueue;

public class PriorityQueueeee {
	
	public static void main(String[] args) {
		
           		PriorityQueue<Integer> p=new PriorityQueue<Integer>();
           		p.add(10);
           		p.add(-23);
           		p.add(89);
           		p.add(45);
           		p.add(-2);
           		p.add(90);
           		
           		System.out.println(p);
           		
           		//return head
           		System.out.println(p.peek());
           		
           		//return and remove head
           		System.out.println(p.poll());
           		
           		//return head
           		System.out.println(p.element());
           		
           		//iterate using foreach loop
           		
           		for(Integer i:p)
           		{
           			System.out.println(i);
           		}
           		
           		//iterate queue using iterate().
           		
           		Iterator<Integer> itr =p.iterator();
           		while(itr.hasNext());
           		{
           			System.out.println(itr.next());
           		}
           		
	}

}
