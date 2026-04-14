package com.Java2.Operator;

public class LogicalOR {

	public static void main(String[] args) {
		int a=10;
		int b=20;
		System.out.println(a<b || a==b);
		
		System.out.println(a>b || a<b);
		
		System.out.println(a>b || a==b);
		
		System.out.println(a<b || a!=b);

	}

}


//output
//true
//true
//false
//true
