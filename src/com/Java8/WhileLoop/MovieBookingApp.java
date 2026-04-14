package com.Java8.WhileLoop;

import java.util.Scanner;

public class MovieBookingApp {
	
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		do {
			System.out.println("WelCome to Movie Booking App");
			System.out.println("1. Durandhar   - 350 Rs");
			System.out.println("2. Dashawatar  - 230 Rs");
			System.out.println("3. Saiyaara    - 150 Rs");
			System.out.println("4. kantara     - 550 Rs");
			System.out.println("5. Exit");
			
			System.out.println("\nEnter your Choice");
			int choice=sc.nextInt();
			
			String movie="";
			int quantity=0;
			int total=0;
			double discount=0.0;
			double finalTotal=0.0;
			
			if(choice==1)
			{
				System.out.println("Enter the quantity");
				quantity=sc.nextInt();
				
				movie="Durandhar";
				total=quantity*350;
				
				if(total>=2000)
				{
					discount=total*0.10;
					finalTotal=total-discount;	
					
				}else if(total >1000 && total <2000)
				{
					discount=total*0.05;
					finalTotal=total-discount;
					
				}
				
				else if(total>500 && total<1000)
				{
					discount=total*0.02;
					finalTotal=total-discount;
				}
				
				else
				{
					System.out.println("No discount");
					discount=0;
				}
				
				
			}
			
			
			else if(choice==2)
			{
				System.out.println("Enter the quantity");
				quantity=sc.nextInt();
				
				movie="Dashawatarr";
				total=quantity*230;
				
				if(total>=2000)
				{
					discount=total*0.10;
					finalTotal=total-discount;	
					
				}else if(total >1000 && total <2000)
				{
					discount=total*0.05;
					finalTotal=total-discount;
					
				}
				
			
				
				else
				{
					System.out.println("No discount");
					discount=0;
				}
				
				
			}
			else if(choice==3)
			{
				System.out.println("Enter the quantity");
				quantity=sc.nextInt();
				
				movie="Saiyyara";
				total=quantity*150;
				
				if(total>=2000)
				{
					discount=total*0.10;
					finalTotal=total-discount;	
					
				}else if(total >1000 && total <2000)
				{
					discount=total*0.05;
					finalTotal=total-discount;
					
				}
				
			
				
				else
				{
					System.out.println("No discount");
					discount=0;
				}
				
				
			}
			else if(choice==4)
			{
				System.out.println("Enter the quantity");
				quantity=sc.nextInt();
				
				movie="Kantara";
				total=quantity*550;
				
				if(total>=2000)
				{
					discount=total*0.10;
					finalTotal=total-discount;	
					
				}else if(total >1000 && total <2000)
				{
					discount=total*0.05;
					finalTotal=total-discount;
					
				}
				
			
				
				else
				{
					System.out.println("No discount");
					discount=0;
				}
				
				
			}
			
			
			else if(choice==5)
			{
				System.out.println("Thank you for using movie App.....");
				break;
			}
			else
			{
			  System.out.println("Invalid choice");	
			  break;
			}
			
			
				System.out.println("Movie tikit Booked Successfully...");
				System.out.println("Movie Name     : " +movie);
				System.out.println("Total quantity : " +quantity);
				System.out.println("Total Discount : " +discount);
				System.out.println("Total Bill     : " +finalTotal);
				System.out.println("Thank you.........");
				
			
			
			
		}while(true);
	}

}


//output
//WelCome to Movie Booking App
//1. Durandhar   - 350 Rs
//2. Dashawatar  - 230 Rs
//3. Saiyaara    - 150 Rs
//4. kantara     - 550 Rs
//5. Exit
//
//Enter your Choice
//2
//Enter the quantity
//8
//Movie tikit Booked Successfully...
//Movie Name     : Dashawatarr
//Total quantity : 8
//Total Discount : 92.0
//Total Bill     : 1748.0
//Thank you.........
//WelCome to Movie Booking App
//1. Durandhar   - 350 Rs
//2. Dashawatar  - 230 Rs
//3. Saiyaara    - 150 Rs
//4. kantara     - 550 Rs
//5. Exit
//
//Enter your Choice
//5
//Thank you for using movie App.....

