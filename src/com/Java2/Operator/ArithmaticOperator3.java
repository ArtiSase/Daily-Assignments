package com.Java2.Operator;

public class ArithmaticOperator3 {
	
	public static void main(String[] args) {
		double salary=50000.00;
		int leaveDays=2;
		int leaveCharges=850;
		int totalleaveCharges=leaveCharges*leaveDays;
		System.out.println("totalleaveCharges is:"+totalleaveCharges);
		salary=salary-totalleaveCharges;
		System.out.println("salary is:"+salary);
		
	}

}

//output
//totalleaveCharges is:1700
//salary is:48300.0

