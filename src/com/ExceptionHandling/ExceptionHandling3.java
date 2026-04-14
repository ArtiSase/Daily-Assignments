package com.ExceptionHandling;

public class ExceptionHandling3 {
	
	public static void main(String[] args) {
		 
		try
		{
			  System.out.println(10/0);
			  
			  String name="Ram";
			  name=null;
			  System.out.println(name.toUpperCase());
			  
			  int num[]= {1,2,3,4,5};
			  System.out.println(num[10]);
			
		}catch(Exception e)          // use to handle all exception at a time work to a multiple catch blocks....
		{
			System.out.println(e.getMessage());
		}
	}

}
