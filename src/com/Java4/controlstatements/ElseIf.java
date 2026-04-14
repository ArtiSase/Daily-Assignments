package com.Java4.controlstatements;

import java.util.Scanner;

public class ElseIf {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your marks:");
		int marks=sc.nextInt();
		
		
		if(marks>90)
		{
			System.out.println("Grade A");
		}
		
		else if(marks<90 && marks>70)
		{
			System.out.println("Grade B");
		}
		
		else if(marks<70 && marks>50)
		{
			System.out.println("Grade C");
		}
		
		else
		{
			System.out.println("Fail");
		}
	}

}


//output
//Enter your marks:
//84
//Grade B

