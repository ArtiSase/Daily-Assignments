package com.StringanditsMethods;

public class ToCharArray {
	
	//convert string to char[].
	
	public static void main(String[] args) {
		
		String s="Aadiandjava";
		char c[]=s.toCharArray();
		
		for(int i=0;i<c.length;i++)
		{
			System.out.println(c[i]);
		}
	}

}

//output
//A
//a
//d
//i
//a
//n
//d
//j
//a
//v
//a

