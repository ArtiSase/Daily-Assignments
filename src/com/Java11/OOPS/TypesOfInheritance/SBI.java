package com.Java11.OOPS.TypesOfInheritance;

public class SBI extends RBI{
	
	SBI(double bankBalance,String accountHolderName,String ifscCode,String branchName,String accountNumber)
	{
		super(bankBalance,accountHolderName,ifscCode,branchName,accountNumber);
	}
	
	public static void main(String[] args) {
		SBI sbi=new SBI(20000.00,"ARTI SASE","SBI1020","Kasar Pimpalgaon","5647258268");
		sbi.calculateYearlyInterest();
		sbi.deposit();
		sbi.withdraw();
		sbi.show();
		
		
	}
}	



	
	
	
	
	
	
	
	
	
	
	


