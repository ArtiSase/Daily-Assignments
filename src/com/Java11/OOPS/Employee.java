package com.Java11.OOPS;

public class Employee {
	
	int id;
	String name;
	double salary;
	static String companyName;
//	void set()
//	{
//		System.out.println("Set method");    //0 parameterized
//	}
//	
//	void set(int i)
//	{
//		System.out.println(i);    // 1 parameterized 
//	}

	void set(int i,String s,double d)
	{
		id=i;
		name=s;
		salary=d;
				
	}
	public static void main(String[] args) {
		
		Employee.companyName="TCS";
		Employee e=new Employee();
//		e.set();
//		e.set(10);
		
		System.out.println(companyName);
		e.set(1, "Arti", 97.40);
		System.out.println(e.id);
		System.out.println(e.name);
		System.out.println(e.salary);
		
		System.out.println("===================================");
		
		Employee e1=new Employee();
		System.out.println(companyName);
		e.set(2, "Pooja", 96.30);
		System.out.println(e.id);
		System.out.println(e.name);
		System.out.println(e.salary);
	}
	
}

//output
//1
//Arti
//97.4


//output


