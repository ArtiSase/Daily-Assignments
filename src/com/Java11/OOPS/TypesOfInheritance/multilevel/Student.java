package com.Java11.OOPS.TypesOfInheritance.multilevel;

public class Student extends Human {
	
	int studentId;
	double marks;
	

	public Student(int studentId,double marks,String name, int age, String address) {
		super(name, age, address);
		this.studentId=studentId;
		this.marks=marks;
		
	}
	
	void showStudent()
	{
		System.out.println("ID :"+studentId);
	    System.out.println("Marks :"+marks);
	    show();
	
	}
	
	
	
	
	

}
