package com.Java4.controlstatements;

import java.util.Scanner;

public class EvenOdd {
	
	public static void main(String[] args) {
		 Scanner sc=new Scanner(System.in);
		 System.out.println("Enter number : ");
		 int num=sc.nextInt();
		 if(num%2==0)
		 {
			 System.out.println("Number is Even");
		 }
		 
		 else
		 {
			 System.out.println("Number is Odd");
		 }
	}

}

//output
//Enter number : 
//12
//Number is Even

