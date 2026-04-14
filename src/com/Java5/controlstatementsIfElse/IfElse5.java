package com.Java5.controlstatementsIfElse;

import java.util.Scanner;

public class IfElse5 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
	    System.out.println("Enter Username.....");
	    String username=sc.next();
	    System.out.println("Enter password :");
	    String password=sc.next();
	    
	    if(username.equals("Arti") && password.equals("arti@1234"))
	    {
	    	System.out.println("Login Successful");
	    }
	    
	    else
	    {
	    	System.out.println("Login Failed");
	    }
	}

}

//output
//Enter Username.....
//Arti
//Enter password :
//arti@1234
//Login Successful
//
