package com.String.java;

public class Demo3 {
	public static void main(String[] args) {
		
	
	
	//String is immutable 
	String city="Pune"; 
	
	//we can't change its value 
	System.out.println(city);
	//so we declare new variable and then change
	
	String updatedcity=city.concat("mumbai");
	System.out.println(updatedcity);
	
	}

}
