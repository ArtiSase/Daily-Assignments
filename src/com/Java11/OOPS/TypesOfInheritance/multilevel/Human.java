package com.Java11.OOPS.TypesOfInheritance.multilevel;

public class Human {
	String name;
	int age;
	String address;
	
	
	public Human(String name, int age, String address) {
		super();
		this.name = name;
		this.age = age;
		this.address = address;
	}


	void show()
	{
		System.out.println("Name :"+name);
		System.out.println("Age  :"+age);
		System.out.println("Address :"+address);
	}

}
