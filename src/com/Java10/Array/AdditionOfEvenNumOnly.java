package com.Java10.Array;

public class AdditionOfEvenNumOnly {
	
	public static void main(String[] args) {
		
		int numbers[]= {10,3,7,42,12};
		int sum=0;
		for(int i:numbers) {
			
			if(i%2==0)
			{
				sum=sum+i;
			}
			
			

		}
		System.out.println(sum);
	}

}


//output
//64
