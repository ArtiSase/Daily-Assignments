package com.Java4.controlstatements;

import java.util.Scanner;

public class StudentMarks {
	
	public static void main(String[] args) {
		 Scanner sc=new Scanner(System.in);
		 System.out.println("Enter Your Marks");
		 float marks=sc.nextFloat();
		 if(marks>95)
		 {
			 System.out.println("Outstanding");
		 }
		 
		 if(marks>75 && marks<95)
		 {
			 System.out.println("Excellent");
		 }
		 
		 if(marks>55 && marks<75)
		 {
			 System.out.println("Good");
		 }
		 
		 if(marks>35  && marks<55)
		 {
			 System.out.println("Poor");
				 
		 }
		 
		 
		 if (marks<35)
		 {
			 System.out.println("Fail");
		 }
	}

}


//output
//Enter Your Marks
//85
//Excellent

