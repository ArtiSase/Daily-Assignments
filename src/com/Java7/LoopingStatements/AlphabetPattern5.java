package com.Java7.LoopingStatements;

public class AlphabetPattern5 {
	
	public static void main(String[] args) {
		
		for(int i=1;i<=5;i++)
		{
			for(char j='E';j>='A';j--)
			{
				System.out.print(j +" ");
			}
			
			System.out.println();
		}
	}

}

//output
//E D C B A 
//E D C B A 
//E D C B A 
//E D C B A 
//E D C B A 

