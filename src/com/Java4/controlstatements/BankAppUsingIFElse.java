package com.Java4.controlstatements;

import java.util.Scanner;

public class BankAppUsingIFElse {
	public static void main(String[] args) {
		
		int pin=1212;
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter your 4 digit pin......");
		int userPin=sc.nextInt();
		if(userPin==pin)
		{
			double balance=1000;
			System.out.println("1.cheak Balance");
			System.out.println("2.Deposit");
			System.out.println("3.withdraw");
			System.out.println("4.Exit");
			
			System.out.println("\nEnter your choice");
			int choice=sc.nextInt();
			
			
			if(choice==1)
			{
				System.out.println("Your Balance = "+balance);
			}
			
			
			
			else if(choice ==2)
			{
				System.out.println("Enter amount for deposit.....");
				int deposit=sc.nextInt();
				
				if(deposit>0)
				{
					balance+=deposit;
					System.out.println("Added balance '"+deposit+"RS'");
					System.out.println("Deposit success:"+balance);
					
				}
				
				else
				{
					System.out.println("Enter valid amount");
				}
				
			}
			
			
			else if(choice ==3)
			{
				System.out.println("Enter amount for withdraw.....");
				int withdraw=sc.nextInt();
				
				if(withdraw>0)
				{
					if(withdraw<=balance)
					{
						balance-=withdraw;
						System.out.println("withdraw success :"+balance);
					}
					else
					{
						System.out.println("Insufficient balance");
					}
				}
				
				else
				{
					System.out.println("Enter valid amount");
				}
			}
			else if(choice ==4)
			{
				System.out.println("Thank you for using Bank app");
				
			}
			
			else
			{
				System.out.println("Enter valid choice from (1 to 4)");
			}
		}
				
			else
			{
				System.out.println("Incorrect pin");
			}
			
			
		
		
	}

}

//output
//Enter your 4 digit pin......
//1212
//1.cheak Balance
//2.Deposit
//3.withdraw
//4.Exit
//
//Enter your choice
//1
//Your Balance = 1000.0
