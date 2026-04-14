package com.Java5.controlstatementsIfElse;

import java.util.Scanner;

public class IFELSE7 {
	
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		int otp;
		otp=(int)(Math.random()*10000);
		System.out.println("You're otp is '"+otp+"' Enter otp :");
		int userOTP=sc.nextInt();
		if(otp==userOTP)
		{
			System.out.println("Login Success");
		}
		
		else 
		{
			System.out.println("login failed");
		}
	}

}

//output
//You're otp is '3166' Enter otp :
//1233
//login failed
//
