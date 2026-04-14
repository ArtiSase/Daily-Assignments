package com.Interface.bbc;

public class SBI implements Bank {
	@Override 
	public void pay(double amount)
	{
		System.out.println("payment done using sbi Rs"+amount);
	}
       
	  

}
