package com.Java10.Array;

import java.util.Scanner;

public class Demo3 {
	
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of array");
		int size=sc.nextInt();
		int[] numbers=new int[size];
		
		for(int i=0;i<size;i++)
		{
			numbers[i]=1;
			
		}
		
		System.out.println("==============================================");
		for(int i=0;i<size;i++)
		{
			System.out.println(numbers[i]);
		}
	}

}

//output
//Enter the size of array
//3
//==============================================
//1
//1
//1
