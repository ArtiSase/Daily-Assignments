package com.Java9.TransferStatementsBreaak;

public class Demo4 {
public static void main(String[] args) {
		
		for(int i=1;i<=5;i++)
		{
			for(int j=1;j<=5;j++)
			{
				System.out.println("Ram");
				if(j==3)
				{
					break;
				}
				
			}
			
			System.out.println("Shyam");
		}
	}

}

//output
//Ram
//Ram
//Ram
//Shyam
//Ram
//Ram
//Ram
//Shyam
//Ram
//Ram
//Ram
//Shyam
//Ram
//Ram
//Ram
//Shyam
//Ram
//Ram
//Ram
//Shyam
