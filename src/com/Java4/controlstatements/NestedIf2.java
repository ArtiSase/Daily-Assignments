package com.Java4.controlstatements;

public class NestedIf2 {
	
	public static void main(String[] args) {
		int num=10;
		if(num<100)//outer if
		{
			System.out.println("outer if");
			if(num>100) //inner if
			{
				System.out.println("inner if");
			}
			
			else
			{
				System.out.println("inner else");
			}
		}
			
			else
			{
				System.out.println("outer else");
			}
				
		
		
	}

}


//output
//outer if
//inner else