package com.Java6.Scanner;

import java.util.Scanner;

public class StringValue {
	
	public static void main(String[] args) {
		
		String str;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Name");
		str=sc.nextLine();
		
		System.out.println("Your Name is "+ str );
	}

}


//output
//Enter Name
//Arti Sase
//Your Name is Arti Sase