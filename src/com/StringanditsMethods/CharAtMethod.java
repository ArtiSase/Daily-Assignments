package com.StringanditsMethods;

public class CharAtMethod {
	
	public static void main(String[] args) {
		
		String str="ARTI";
		System.out.println(str.charAt(1));
		
		System.out.println(str.charAt(30));  //StringIndexOutOfBoundException will be come
	}

}

//output
//R
