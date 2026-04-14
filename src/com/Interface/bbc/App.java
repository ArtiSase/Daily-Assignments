package com.Interface.bbc;

public class App {
	public static void main(String[] args) {
//		SBI sbi=new SBI();
//		sbi.pay(7888);
//		
//		AXIS axis=new AXIS();
//		axis.pay(7888);
//		
//		HDFC hdfc=new HDFC();
//		hdfc.pay(7888);
		
		
		//or
		
		//upcasting in java 
		
		Bank sbi=new SBI();
		sbi.pay(1000);
	
		Bank axis=new AXIS();
		axis.pay(2000);
		
		Bank hdfc=new HDFC();
		hdfc.pay(3000);
	
		
	}

}

//output
//payment done using sbi Rs1000.0
//payment done using axis Rs2000.0
//payment done using hdfc Rs 3000.0

