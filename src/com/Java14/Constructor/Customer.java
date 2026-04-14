package com.Java14.Constructor;

public class Customer {
	
	
	//Constructor overloading to acheive constructor chaining
	Customer()
	{
		System.out.println("0 parameterized Constructor");
	}
	
	Customer(int a)
	{
		System.out.println("1 parameterized Constructor");
	}
	
	
	Customer(int a,int b)
	{
		System.out.println("2 parameterized constructor");
	}
	
	
	public static void main(String[] args) {
		
		Customer c1=new Customer();
		Customer c2=new Customer(10);
		Customer c3=new Customer(10,20);
		
	}	
}

//output
//0 parameterized Constructor
//1 parameterized Constructor
//2 parameterized constructor
