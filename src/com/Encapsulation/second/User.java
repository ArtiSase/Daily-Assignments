package com.Encapsulation.second;

public class User {
	
	private String username;
	private String password;
	
	public String getUsername() 
	{
		
		//conditions/validations
		
		if(password.equals("1212"))
		{
			return username;
		}
		return "Password not matched...";
		
	}
	
	
	public void setUsername(String username) 
	{
		//conditions/validations
        if(password.equals("1212"))
        {
        	this.username = username;
        	}else
        {
        	   this.username="password not matched";
        }
		
	}
	
	
	public String getPassword() 
	{
		return password;
	}
	
	public void setPassword(String password) 
	{
		this.password = password;
	}
	
	

}


