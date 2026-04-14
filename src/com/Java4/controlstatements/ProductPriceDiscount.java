package com.Java4.controlstatements;

import java.util.Scanner;

public class ProductPriceDiscount {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter product price");
		double price=sc.nextDouble();
		
		if(price>10000)
		{
			double discount=price*0.10;   //0.10 means 10% discount
			double finalPrice=price-discount;
			System.out.println("You got 10% Discount : "+discount);
			System.out.println("Your Final Price is : "+finalPrice);
		}
		
		else if(price<10000 && price>5000)
		{
			double discount=price*0.05;
			double finalPrice=price-discount;
			System.out.println("You got 5% Discount: "+discount);
			System.out.println("Your Final price :"+finalPrice);
		}
		
		else if(price<5000 && price>1000)
		{
			double discount=price*0.02;
			double finalPrice=price-discount;
			System.out.println("You got 2% Discount: "+discount);
			System.out.println("Your Final price :"+finalPrice);
		}
		
		else
		{
			System.out.println("No discount");
		}
	}

}


//output
//Enter product price
//7000
//You got 5% Discount: 350.0
//Your Final price :6650.0

