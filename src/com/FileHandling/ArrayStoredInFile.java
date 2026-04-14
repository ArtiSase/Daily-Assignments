package com.FileHandling;

import java.io.FileWriter;
import java.io.IOException;

public class ArrayStoredInFile {
	public static void main(String[] args) {
		

	
	try
	{
		FileWriter fw=new FileWriter("C:\\Users\\HP\\Desktop\\FileHandling\\Array.txt");
		int num[]= {10,20,30,40,50};
		
		for(int i=0;i<num.length;i++)
		{
			fw.write("\n At index  "+ i + ":"+num[i]);
		}
		

		fw.flush();
		
	}catch(IOException i)
	{
		i.printStackTrace();
	}
	
		
	

	}
}
	

