package com.Interface.abc;

public class Demo implements Test1,Test2,Test3{

	@Override
	public void add() {
		System.out.println("add method");
		
		
	}

	@Override
	public void fun() {
		System.out.println("fun method");
		
	}

	@Override
	public void login() {
		System.out.println("login method");
	   
	}
	
	public static void main(String[] args) {
		
	
	Demo d=new Demo();
	d.login();
	d.fun();
	d.add();
	
	
	}
}


//output
//login method
//fun method
//add method
