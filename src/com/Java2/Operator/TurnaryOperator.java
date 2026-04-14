package com.Java2.Operator;

public class TurnaryOperator {
	
	public static void main(String[] args) {
		 System.out.println((10>20)? "Hii":"Hello");
		 
		 System.out.println((10<20)? "Hii":"Hello");
		 
		 
		 double salary=50000.00;
		 int exp=5;
		 double totalsalary=(exp>5)?salary+5000 : salary+2000;
		 
		 System.out.println(totalsalary);
		 
				 
	}
	

}


//output

//Hello
//Hii

//52000.0

