package com.Java7.LoopingStatements;

public class StarPattern4 {
	
	public static void main(String[] args) {
		
		for(int i=1;i<=5;i++)
		{
			for(int j=1;j<=5;j++)
			{
				
				if(j==2)
				{
					System.out.print("0 ");
				}
				else if(i==1 || i==5)
				{
					System.out.print("# ");
				}
				
				else if(i==3)
				{
					System.out.print("$ ");
				}
				
				else
				{
					System.out.print("* ");
				}
			}
			
			System.out.println();
		}
	}

}

//output
//# 0 # # # 
//* 0 * * * 
//$ 0 $ $ $ 
//* 0 * * * 
//# 0 # # # 

