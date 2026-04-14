package com.Interface.bbc;

public class HDFC implements Bank{
	
	@Override
	public void pay(double amount)
	{
		System.out.println("payment done using hdfc Rs "+amount);
	}
	
	

}
