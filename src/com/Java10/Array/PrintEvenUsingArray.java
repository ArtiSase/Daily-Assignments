package com.Java10.Array;

public class PrintEvenUsingArray {
	
	public static void main(String[] args) {
		
		int num[]= {1,2,4,5,3,56,6,3,85,2323,7};
		for(int n:num)
		{
			if(n%2==0)
			{
				System.out.println(n);
			}
		}
			
		
	}

}

//output
//2
//4
//56
//6
