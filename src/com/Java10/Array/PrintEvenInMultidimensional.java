package com.Java10.Array;

public class PrintEvenInMultidimensional {
	public static void main(String[] args) {
		

	int numbers[][]=new int[2][2];
	numbers[0][0]=333;
	numbers[0][1]=444;
	numbers[1][0]=555;
	numbers[1][1]=666;
	
	for(int i=0;i<2;i++)
	{
		for(int j=0;j<2;j++)
		{
			if(numbers[i][j]%2==0)
			System.out.println(numbers[i][j]);
		}
	  }
	}
}


//output
//444
//666