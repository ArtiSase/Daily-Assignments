package com.ExceptionHandling.Throw2;

public class Test {
	
	double balance=1000;
	
	void deposit(double amount)
	{
		if(amount >0)
		{
			balance+=amount;
			System.out.println("Deposited..."+balance);
		}
		
		else
		{
			throw new InvalidAmountException("Amount should be greater than 0");
		}
	}
	
	
//	public static void main(String[] args) {
//		
//		Test t=new Test();
//		
//		                   
//		t.deposit(100);    
//	
//		
//	}
//
//}


//output
//for positive deposit is Deposited...1100.0
	
	
	
	public static void main(String[] args) {
		
		Test t=new Test();
		
		try {
		t.deposit(-10);
		}catch(InvalidAmountException i)
		{
			System.out.println(i.getMessage());
		}
		
		
	}
}

//output
//Amount should be greater than 0


