package com.Java15.polymorphism.MethosOverriding;

import javax.security.auth.Subject;

public class JavaDeveloper extends Employee{

	@Override
	void calculateSalary()
	{
		workingDays=22;
		perDaySalary=1150;
		totalSalary=workingDays*perDaySalary;
		
		System.out.println("Total salary of javadeveloper :"+totalSalary);
	}
	
	public static void main(String[] args) {
		
		Employee e=new Employee();
		e.calculateSalary();
		
		JavaDeveloper j=new JavaDeveloper();
		j.calculateSalary();
	}
	
}


//output
//Total salary of Employee :16500.0
//Total salary of javadeveloper :25300.0
