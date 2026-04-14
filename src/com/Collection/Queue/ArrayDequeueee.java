package com.Collection.Queue;

import java.util.ArrayDeque;

public class ArrayDequeueee {
	
	public static void main(String[] args) {
		
		ArrayDeque<String> a=new ArrayDeque<String>();
		a.add("Ram");
		a.add("Hari");
		a.add("Shyam");
		a.add("aakash");
		a.add("prakash");
		a.add("laxman");
		
		System.out.println(a);
		
		//return head
		System.out.println(a.peek());
		
		//first
		System.out.println(a.peekFirst());
		
		//last
		System.out.println(a.peekLast());
		
		//remove head
		System.out.println(a.poll());
		System.out.println(a);
		
		//remove head
		System.out.println(a.pollFirst());
		
		//remove last
		System.out.println(a.pollLast());
		
		//remove head
		System.out.println(a.pop());
		
		
	}

}
