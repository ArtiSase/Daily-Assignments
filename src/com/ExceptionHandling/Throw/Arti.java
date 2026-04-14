package com.ExceptionHandling.Throw;

public class Arti {
	
	void cheak()
	{
		int age=13;
		if(age >= 18)
		{
			System.out.println("User is eligible for driving........");
		}
		
		else {
			// we need to use throw keyword beacause this output is send to the client not on a console.
		    //this is object of AgeNotValidException class. 
			throw new AgeNotValidException("User is not eligible for Driving...");
			
		}
			
			
	}
	
	public static void main(String[] args) {
		 Arti arti=new Arti();
		 try {
			 arti.cheak();
		 }catch(AgeNotValidException a)
		 {
			 System.out.println(a.getMessage());
		 }
		 
	}

}



//output
//User is not eligible for Driving...

