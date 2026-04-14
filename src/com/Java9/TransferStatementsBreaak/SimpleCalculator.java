package com.Java9.TransferStatementsBreaak;

import java.util.Scanner;

public class SimpleCalculator {
	
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		boolean x=true;
		do {
			
			System.out.println("1. Addition");
			System.out.println("2. Subtraction");
			System.out.println("3. Multiplication");
			System.out.println("4. Division");
			System.out.println("5. Exit");
			
		System.out.println("Enter choice");
		int choice=sc.nextInt();
		
		switch(choice)
		{
		case 1:
			System.out.println("Enter first number");
			int num1=sc.nextInt();
			
			System.out.println("Enter second Number");
			int num2=sc.nextInt();
			
			System.out.println("Addition :"+(num1+num2));
			break;
			
		case 2:
			System.out.println("Enter first number");
			int num3=sc.nextInt();
			
			System.out.println("Enter second Number");
			int num4=sc.nextInt();
			
			System.out.println("Subtraction :"+(num3-num4));
			break;
		case 3:
			System.out.println("Enter first number");
			int num5=sc.nextInt();
			
			System.out.println("Enter second Number");
			int num6=sc.nextInt();
			
			System.out.println("Multiplication :"+(num5*num6));
			break;
			
		case 4:
			System.out.println("Enter first number");
			int num7=sc.nextInt();
			
			System.out.println("Enter second Number");
			int num8=sc.nextInt();
			
			System.out.println("Division  :"+(num7/num8));
			break;
			
		case 5:
			System.out.println("Thank you......");
			x=false;
			
			default:
				System.out.println("Invalid Operator");
			
		}
		
		
		
		
		

		
		}while(x);
	}
		

}


//output
//1. Addition
//2. Subtraction
//3. Multiplication
//4. Division
//5. Exit
//Enter choice
//1
//Enter first number
//10
//Enter second Number
//20
//Addition :30
//1. Addition
//2. Subtraction
//3. Multiplication
//4. Division
//5. Exit
//Enter choice
//2
//Enter first number
//12
//Enter second Number
//14
//Subtraction :-2
//1. Addition
//2. Subtraction
//3. Multiplication
//4. Division
//5. Exit
//Enter choice
//3
//Enter first number
//134
//Enter second Number
//455
//Multiplication :60970
//1. Addition
//2. Subtraction
//3. Multiplication
//4. Division
//5. Exit
//Enter choice
//4
//Enter first number
//25
//Enter second Number
//5
//Division  :5
//1. Addition
//2. Subtraction
//3. Multiplication
//4. Division
//5. Exit
//Enter choice
//5
//Thank you......
//Invalid Operator

