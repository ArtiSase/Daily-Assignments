package com.Java11.OOPS.Inheritance;

public class Student {
	
	int studentId;
	String studentName;
	String address;
	
	
	void show()
	{
		System.out.println("Student id = "+studentId);
		System.out.println("Student Name ="+studentName);
		System.out.println("Student address ="+address);
		
	}
	
	void study()
	{
		System.out.println("Student is studying");
	}
	
	void attendClass()
	{
		System.out.println("Student is attending class");
	}

}
