package com.ExceptionHandling.Throw;

//runtime exception is a parent of AgeNotValidException
//it is a RunTime time exception 

public class AgeNotValidException extends RuntimeException {
	
	public AgeNotValidException(String msg)
	{
		super(msg);
	}

}
