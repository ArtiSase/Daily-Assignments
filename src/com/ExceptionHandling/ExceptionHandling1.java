package com.ExceptionHandling;

public class ExceptionHandling1 {
	public static void main(String[] args) {
		
		try
		{
			System.out.println(10/0);
		}catch(ArithmeticException e)
		{
			System.out.println("Can't divide by zero");  //userdefined message
			System.out.println(e.getMessage()); //predefined message
			e.printStackTrace();                //Exception name, method , exception No of line 
		}
		
		System.out.println("Hii");
		System.out.println("Hello");
		System.out.println("i am arti");
	}

}


//output
//Can't divide by zero
//Hii
//Hello
//i am arti
//
