package com.Java10.Array;

public class AdditionOfArrayList {
	
	public static void main(String[] args) {
		
		int sum=0;
		int numbers[]= {10,20,30,40,50};
		for(int s:numbers)
		{
			sum=sum+s;
		}
		
		System.out.println(sum);
	}

}


//output
//150
