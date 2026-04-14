package com.Java11.OOPS.Inheritance3;

public class InstaUser extends User{
     
	int id=22;
	
	void bankBalance()
	{
		System.out.println("bank balance is 300000");
	}
	
	void show()
	{
		System.out.println(id); //own
		System.out.println(super.id);  //parent
	    bankBalance();
	    super.bankBalance();
	}
	
	public static void main(String[] args) {
		
		InstaUser i=new InstaUser();
		i.show();
	}
}


//output
//22
//11
//bank balance is 300000
//bank balance is 1000
