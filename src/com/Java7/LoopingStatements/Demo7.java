package com.Java7.LoopingStatements;

public class Demo7 {
	
	public static void main(String[] args) {
		
		for(int i=1;i<=100;i++)
		{
			if(i%3==0 && i%5==0)
			{
				System.out.println(i);
			}
		}
	}

}

//output
//15
//30
//45
//60
//75
//90
