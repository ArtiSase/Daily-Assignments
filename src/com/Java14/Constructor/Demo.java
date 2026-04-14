package com.Java14.Constructor;

public class Demo {
	
	Demo()
	{
		this(10);
		System.out.println("0 parameterized Constructor");
	}
	
	Demo(int a)
	{
		this(10,20);
		System.out.println("1 parameterized Constructor");
	}
	
	
	Demo(int a,int b)
	{
		System.out.println("2 parameterized constructor");
	}
	
	
	public static void main(String[] args) {
		
		Demo c1=new Demo();
		
		
	}	
}


//output
//2 parameterized constructor
//1 parameterized Constructor
//0 parameterized Constructor

