package com.Java14.Constructor;

public class User {
	User()
	{
		System.out.println("Default Constructor Called");
	}
	
	User(int id)
	{
		System.out.println("Parameterized Constructor Called "+id);
	}
	
	
	
	void m1()
	{
		System.out.println("m1 method called");
	}
	
	public static void main(String[] args) {
		
		User user=new User(); //for each object constructor call only one time.
		User user2=new User(10);
		user.m1();
		user.m1();               //for each object method call multiple times.
	}

}


//output
//Default Constructor Called
//Parameterized Constructor Called 10
//m1 method called
//m1 method called
