package com.Java11.OOPS;

public class Student {
	
	int id;
	String name;
	double marks;
	
	public static void main(String[] args) {
		
		Student student=new Student();
		student.id=101;
		student.name="Arti";
		student.marks=78.90;
		
		System.out.println(student.id);
		System.out.println(student.name);
		System.out.println(student.marks);
//		System.out.println(student);   //print address of object
		
//		Student student1=new Student();    //we can create multiple objects of one class.
//		Student student2=new Student();
		
//		System.out.println(student.id);
//		System.out.println(student.name);
//		System.out.println(student.marks);

		
		
	}

}

//output
//0
//null
//0.0

//output
//101
//Arti
//78.9

