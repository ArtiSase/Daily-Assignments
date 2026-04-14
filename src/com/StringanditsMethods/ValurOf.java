package com.StringanditsMethods;

public class ValurOf {
	
	//convert char[] into string.
	
	public static void main(String[] args) {
		
		char c[]= {'R', 'A','M'};
		String s1=String.valueOf(c);
		
		System.out.println(s1);
		
		
		int num=100;
		String s2=String.valueOf(num);
		
		System.out.println(s2);
		System.out.println(s2.length());
	}

}

//output
//RAM

//100
//3
