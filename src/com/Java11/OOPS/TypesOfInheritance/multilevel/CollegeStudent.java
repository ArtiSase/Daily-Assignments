package com.Java11.OOPS.TypesOfInheritance.multilevel;

public class CollegeStudent extends Student{

	String collegeName;
	String year;
	public CollegeStudent(String collegeName,
	String year,int studentId, double marks, String name, int age, String address) {
		super(studentId, marks, name, age, address);
	    this.collegeName=collegeName;
	    this.year=year;
	}
	
	
	void showClgData()
	{
		System.out.println("ClgName : "+collegeName);
	    System.out.println("Year    : "+year);
	    show();
	    showStudent();
	}
	
	

}
