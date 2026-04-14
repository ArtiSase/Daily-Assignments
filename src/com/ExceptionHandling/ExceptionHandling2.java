package com.ExceptionHandling;

public class ExceptionHandling2 {
	
	public static void main(String[] args) {
		 
		int num[]= {1,2,3,4,5};
		try
		{
			System.out.println(num[10]);
		}catch(ArrayIndexOutOfBoundsException a){
			System.out.println(a.getMessage());     //predefined message/system message
		}
		
		System.out.println("Hii");
		System.out.println("Hello");
	}

}


//output
//Index 10 out of bounds for length 5
//Hii
//Hello
//
