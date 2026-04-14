package com.Java9.TransferStatementsBreaak;

public class Continue1 {
	
	public static void main(String[] args) {
		
		for(int i=1;i<=10;i++)
		{
		   if(i==2)
		   {
			   continue;
		   }
		   
		   System.out.println(i);
		}
	}

}


//output
//1
//3
//4
//5
//6
//7
//8
//9
//10

