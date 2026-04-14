package com.Java11.OOPS.Inheritance;

public class CollegeStudent extends Student{
	         //child                parent
	public static void main(String[] args) {
		
		CollegeStudent cs=new CollegeStudent();
		cs.study();
		cs.attendClass();
		cs.studentId=101;
		cs.studentName="Arti";
		cs.address="Pune";
		
		cs.show();
		
	}

}

//output
//Student is studying
//Student is attending class
//Student id = 101
//Student Name =Arti
//Student address =Pune

