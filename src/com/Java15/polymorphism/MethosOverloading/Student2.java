package com.Java15.polymorphism.MethosOverloading;

public class Student2 {
	
	void study()
	{
		System.out.println("student is doing study using notebook");
	}
	
	
	void study(int i)
	{
		System.out.println("student is doing study using mobile");
	}
	
	void study(int i,int j)
	{
		System.out.println("student is doing study using laptop");
	}
	
	public static void main(String[] args) {
		
		Student2 s1=new Student2();
		s1.study();
		s1.study(10);
		s1.study(10,20);
	}

}


//output
//student is doing study using notebook
//student is doing study using mobile
//student is doing study using laptop
