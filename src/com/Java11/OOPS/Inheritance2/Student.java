package com.Java11.OOPS.Inheritance2;

public class Student {
	
	 Student(int id,String name,String address)
	 {
		 //by default super will be call...
		 //System.out.println("Student Constructor called");
	     this.studentId=id;
	     this.studentName=name;
	     this.address=address;
	     
	 }
	 
	 int studentId;
	 String studentName;
	 String address;
	 
	 void show()
	 {
		 System.out.println("Student Id :"+studentId);
		 System.out.println("student Name :"+studentName);
		 System.out.println("student address :"+address);
	 }

}
