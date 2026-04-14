package com.Encapsulation;

public class Demo {
	public static void main(String[] args) {
		
		
		User user=new User();
		
		user.setUsername("Ram");
		System.out.println(user.getUsername());
		
		
		user.setPassword("1212");
		System.out.println(user.getPassword());
		
	}
	

}


//output
//Ram
//1212

