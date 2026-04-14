package com.Java10.Array;

public class SkipNegativeNumfromArray {
	
	public static void main(String[] args) {
		
		int numbers[]= {1,-2,3,-4,8};
		
		for(int s:numbers)
		{
			if(s>0)
			System.out.println(s);
		}
	}

}

//output
//1
//3
//8

