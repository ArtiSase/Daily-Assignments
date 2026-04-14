package com.Java11.OOPS.TypesOfInheritance;

public class RBI {
	
	double bankBalance;
	String accountHolderName;
	String ifscCode;
	String branchName;
	String accountNumber;
	
	
	
	RBI(double bankBalance,String accountHolderName,String ifscCode,String branchName,String accountNumber)
	{
		this.bankBalance=bankBalance;
		this.accountHolderName=accountHolderName;
		this.ifscCode=ifscCode;
		this.branchName=branchName;
		this.accountNumber=accountNumber;
	}
	
	
	
	void show()
	{
		System.out.println("BankBalance       = "+bankBalance);
		System.out.println("AccountHolderName = "+accountHolderName);
		System.out.println("IfSC code         ="+ifscCode);
		System.out.println("branch name       ="+branchName);
		System.out.println("accountNumber     ="+accountNumber);
	}
	void calculateYearlyInterest()
	{
		
	}
	
	void deposit()
	{
		
	}
	
	void withdraw()
	{
		
	}

}
