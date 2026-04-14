package com.Interface.bbc;

public class AXIS implements Bank{
	
	@Override
	public void pay(double amount)
	{
		System.out.println("payment done using axis Rs"+amount);
	}
	
	

}
