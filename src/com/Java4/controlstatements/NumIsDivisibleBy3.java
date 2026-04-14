package com.Java4.controlstatements;

import java.util.Scanner;

public class NumIsDivisibleBy3 {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Your Number  :: ");
		int num=sc.nextInt();
		if(num%3==0)
		{
			System.out.println("Number is divisible by 3");
		
		}
		
		else
		{
			System.out.println("Number is  not divisible by 3");
		}
	}

}


//output
//Enter Your Number  :: 
//12
//Number is divisible by 3
