package com.Interface;

public interface Test {
	
	int id=101;   //public static final bydefault
	
	public static final int age=23;
	
	void login();    // bydefault public abstract
	public abstract void register();
	
	// after java 8 
	//static method
	
	static void m1()
	{
		
		
		System.out.println("Static method");
	}
	
	//default method
	
	default void m2()
	{
		m3();  //call private method.
		System.out.println("default method");
	}
	
	//private mathod
	
	private void m3()
	{
		System.out.println("private method");
	}
	
	

}
