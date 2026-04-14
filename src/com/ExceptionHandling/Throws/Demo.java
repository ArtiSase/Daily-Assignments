package com.ExceptionHandling.Throws;

public class Demo {
	
	void add() throws ArithmeticException
	{
		int x=10;
		System.out.println(x/10);
	}
	
	public static void main(String[] args) {
		Demo d=new Demo();
		try
		{
			d.add();
		}catch(ArithmeticException e)
		{
			System.out.println(e.getMessage());
		}
	}

}



//output
//1

