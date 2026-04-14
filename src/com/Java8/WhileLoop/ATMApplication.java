package com.Java8.WhileLoop;

import java.util.Scanner;

public class ATMApplication {
	public static void main(String[] args) {
		
		int attempts=0;
		Scanner sc=new Scanner(System.in);
		int pin=1212;
		double balance=5000;
		while(attempts<3)
		{
			System.out.println("Enter your Pin.....");
			int userPin=sc.nextInt();
			if(userPin==pin)
			{
				System.out.println("Pin Verified...");
				System.out.println("WelCome to the Bank App.....\n");
				System.out.println("1.cheak Balance");
				System.out.println("2.Deposit");
				System.out.println("3.withdraw");
				System.out.println("4.Exit");
				
				System.out.println("Enter your choice");
				int choice=sc.nextInt();
				
				if(choice==1)
				{
					System.out.println("Your Balance = "+balance);
				}
				
				
				else if(choice ==2)
				{
					System.out.println("Enter amount.....");
					int amount=sc.nextInt();
					
					if(amount>0)
					{
						balance+=amount;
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
					break;

				}
				
				else
				{
					System.out.println("Enter valid choice from (1 to 4)");
				}
			}
					
			
			else
			{
				attempts++;
				
				System.out.println("Incorrect Pin......Attempts left: "+(3-attempts));
				
				if(attempts==3)
				{
					System.out.println("Account locked due to multiple Incorrect Actions.");
				}
				
			}
		}
	}

}


//output
//Enter your Pin.....
//1212
//Pin Verified...
//WelCome to the Bank App.....
//
//1.cheak Balance
//2.Deposit
//3.withdraw
//4.Exit
//Enter your choice
//2
//Enter amount.....
//500
//Deposit success:5500.0
//Enter your Pin.....
