package com.Java15.polymorphism.MethosOverloading;

import java.util.Scanner;

public class Instagram {
	
	void login()
	{
		int otp=(int)(Math.random()*10000);
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your otp: "+otp);
		int userOtp=sc.nextInt();
		if(userOtp==otp)
		{
			System.out.println("Login success ");
		}
		
		else
		{
			System.out.println("Login failed");
		}
	}
	
	void login(String username,String password)
	{
		if(username.equals("Ram") && password.equals("2323"))
		{
			System.out.println("Login success");
		}
		
		else
		{
			System.out.println("Login failed");
		}
	}
	
	
	public static void main(String[] args) {
		Instagram i=new Instagram();
		//i.login();
		i.login("Ram", "2323");
	}

}

//output
//Enter your otp: 5660
//5660
//Login success 


//output

//Login success


