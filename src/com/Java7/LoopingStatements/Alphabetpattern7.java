package com.Java7.LoopingStatements;

public class Alphabetpattern7 {
	
	public static void main(String[] args) {
		for(int i=1;i<=5;i++)
		{
			for(char j='A';j<='E';j++)
			{
				if(i==3)
				{
					System.out.print("* ");
				}
				
				else if(i==1)
				{
					System.out.print("% ");
				}
				
				else if(i==5)
				{
					System.out.print("0 ");
				}
				else
				{
					System.out.print(i+" ");
				}
				

				
			}
			
			System.out.println();

			
			
		}
	}

}

//output
//% % % % % 
//2 2 2 2 2 
//* * * * * 
//4 4 4 4 4 
//0 0 0 0 0 
