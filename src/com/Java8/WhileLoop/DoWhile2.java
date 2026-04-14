package com.Java8.WhileLoop;

import java.util.Scanner;

public class DoWhile2 {
	
	public static void main(String[] args) {
		
		
		//interview question
		//Take the number from user till the user is not entering positive number.
		Scanner sc=new Scanner(System.in);
		int num;
		do
		{
			System.out.println("Enter Number.....");
			num=sc.nextInt();
			if(num<0)
			{
				System.out.println("number is invalid.");
			}
			
			if(num>0)
			{
				System.out.println("Your number is: "+num);
			}
	
		}while(num<0);
		
	}

}


//output
//Enter Number.....
//-13
//number is invalid.
//Enter Number.....
//12
//Your number is: 12
//
