package com.Java10.Array;

public class AdditionOfOddNumOnly {
	
	public static void main(String[] args) {
		
		int numbers[]= {10,30,43,79,3,1};
		int sum=0;
		
		for(int s:numbers)
		{
			if(s%2!=0)
			{
				sum=sum+s;
			}
		}
		
		System.out.println("sum : "+sum);
			
			
	}

}

//output
//sum : 126
