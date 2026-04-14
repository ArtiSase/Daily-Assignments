package com.Java4.controlstatements;

import java.util.Scanner;

public class NumIsDivisibleBy3And5 {
	
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:");
		int num=sc.nextInt();
		
		if(num%3==0 && num%5==0)
		{
			System.out.println("number is divisible by 3 and 5");
		}
		
		else
		{
			System.out.println("Number is not divisible by 3  and 5");
		}
	}

}


//output
//Enter a number:
//13
//Number is not divisible by 3  and 5