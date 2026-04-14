package com.Interface;

public class Demo implements Test{

	//provide body to abstract method but method 
	//signature should be same with public keyword.
	public void login() 
	{
		System.out.println("login");
	}
	
	public void register()
	{
		System.out.println("register");
	}
	
	public static void main(String[] args) {
		
		Demo d=new Demo();
		d.login();
		d.register();
		
		System.out.println(Test.id);
		 
		System.out.println(Test.age);
		
		//default method implemented class chya object ne call hote
		d.m2();
		
		//m1 is a static method so call using classname
		//means to interface name
		
		Test.m1();
		
		//private cannot be access outside the interface.
		//d.m3();
		//so call private method in default method in interface 
		//if we call m2() then m3() is call automatically.
		//if we can call in static then create it static firstly.
		
		
		
		
	}

}

//output
//login
//register
//101
//23
//private method
//default method
//Static method
//
