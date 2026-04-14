package com.Java9.TransferStatementsBreaak;

public class Demo3 {

	public static void main(String[] args) {
		
		for(int i=1;i<=5;i++)
		{
			for(int j=1;j<=5;j++)
			{
				System.out.println("Ram");
				break;
			}
			
			System.out.println("Shyam");
		}
	}
}

//output
//Ram
//Shyam
//Ram
//Shyam
//Ram
//Shyam
//Ram
//Shyam
//Ram
//Shyam

