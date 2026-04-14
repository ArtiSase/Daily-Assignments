package com.ExceptionHandling.Throw3;

public class Withdraw {

	double balance = 1000;

	void withdraw(double amount) 
	{
		if (amount > 0) 
		{

			if (amount <= balance)
			{
               balance-=amount;
               System.out.println("withdraw success"+balance);
			} 
			else {
				throw new InsfficientBalanceException("Insufficient Balance");
			}
		} else {
			throw new InvalidAmountException("Amount should be greater than 0");
		}

	}
	
	
	public static void main(String[] args) {
		
		Withdraw w=new Withdraw();
		try {
		w.withdraw(-20);
		}catch(InsfficientBalanceException  |InvalidAmountException i)
		{
			System.out.println(i.getMessage());
		}
		
		
	}
}


//output
//Amount should be greater than 0

