package com.ExceptionHandling.Throw4;

public class Practice {
	
	String getUserById(int id)
	{
		if(id==1)
		{
			return "Ram";
		}
		
		else if(id==2)
		{
			return "shyam";
		}
		
		else if(id==3)
		{
			return "hari";
		}
	
		
		else
		{
			throw new UserNotFoundexception("user is not found with id "+id);
		}
		
	}

	
	public static void main(String[] args) {
		Practice practice=new Practice();
		try
		{
			String user=(practice.getUserById(40));
			System.out.println("User="+user);
		
		}catch(UserNotFoundexception u)
		{
			System.out.println(u.getMessage());
		}
		
		
	}
}


//output
//user is not found with id 40
