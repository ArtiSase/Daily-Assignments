package com.Java12.Variables;

public class Employee {
	
	int id;
	String name;
	double salary;
	static String companyName;
	
	void work(int i)
	{
		int x=10;
	}
	
	public static void main(String[] args) {
		
		Employee.companyName="TCS";
		Employee e1=new Employee();
		e1.id=101;
		e1.name="Arti";
		e1.salary=50000.00;
		
		System.out.println(companyName);
		System.out.println(e1.id);
		System.out.println(e1.name);
		System.out.println(e1.salary);
		
		System.out.println("===========================");
		
		Employee e2=new Employee();
		e2.id=102;
		e2.name="Pooja";
		e2.salary=60000.00;
		
		System.out.println(companyName);
		System.out.println(e2.id);
		System.out.println(e2.name);
		System.out.println(e2.salary);
		
		System.out.println("===========================");
	}
}

//output
//TCS
//101
//Arti
//50000.0
//===========================
//TCS
//102
//Pooja
//60000.0
//===========================
