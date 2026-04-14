package com.StringanditsMethods;

public class EqualsMethod {
	
	public static void main(String[] args) {
		
		String s1="Arti";
		String s2="arti";
		
		//== operator is used to cheak memory address and return boolean .
		System.out.println(s1==s2);
		
		//.equals method is used to cheak strings are same or not.
		System.out.println(s1.equals(s2));
	}

}

//output
//true
//true
