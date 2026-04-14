package com.Java10.Array;

import java.util.Scanner;

public class Demo4 {
	
public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of array");
		int size=sc.nextInt();
		int[] numbers=new int[size];
		
		for(int i=0;i<size;i++)
		{
			
			System.out.println("Enter value for index :"+i);
			numbers[i]=sc.nextInt();
			
		}
		
		System.out.println("==============================================");
		for(int i=0;i<size;i++)
		{
			System.out.println("Value at index '"+i+"'" +numbers[i]);
		}
	}

}

//output
//Enter the size of array
//3
//Enter value for index :0
//12
//Enter value for index :1
//56
//Enter value for index :2
//3
//==============================================
//Value at index '0'12
//Value at index '1'56
//Value at index '2'3

