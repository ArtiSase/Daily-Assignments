package com.Java4.controlstatements;

import java.util.Scanner;

public class IFStatements {
	
	public static void main(String[] args) {
		String username;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your username");
		username=sc.nextLine();
		if(username.length()<5)
		{
			System.out.println("Usernam should be atleast 5 or more characters");
			return;
		}
		
		if(username.length()>=5)
		{
			System.out.println("Username is correct:"+username);
		}
		
		System.out.println("Enter your password");
		String password=sc.nextLine();
		if(password.length()<8)
		{
			System.out.println("Invalid password !!!!! password should be atleast 8 or more characters");
			
		}
        
		if(password.length()>=8)
		{
			System.out.println("Your Password is: "+password);
		}
		
		if(username.equals("aadiandjava") && (password.equals("aadi@1234")))
	    {
			System.out.println("login successful");
			
		}
		
		if(!username.equals("aadiandjava") || (!password.equals("aadi@1234")))
	    {
			System.out.println("login Failed");
			
		}
		
		
	}

}



//output
//Enter your username
//aadiandjava
//Username is correct:aadiandjava
//Enter your password
//aadi@1234
//Your Password is: aadi@1234
//login successful
//
