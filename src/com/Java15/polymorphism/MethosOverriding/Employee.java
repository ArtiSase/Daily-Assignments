package com.Java15.polymorphism.MethosOverriding;

public class Employee {
	
	int workingDays;
	int perDaySalary;
	double totalSalary;
	void calculateSalary()
	{
		workingDays=22;
		perDaySalary=750;
		totalSalary=workingDays*perDaySalary;
		
		System.out.println("Total salary of Employee :"+totalSalary);
	}
	

}
