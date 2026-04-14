package com.Java11.OOPS.Inheritance2;

public class CollegeStudent extends Student{
	
	CollegeStudent(int id,String name,String address)
	{
		//super(); ==> used to call parent class constructor.
		super(id,name,address);
		System.out.println("College Student Constructor");
	}
	
	public static void main(String[] args) {
		
		CollegeStudent cs=new CollegeStudent(101,"Ram","Pune");
		cs.show();
	}

}

//output
//College Student Constructor
//Student Id :101
//student Name :Ram
//student address :Pune




