package com.FileHandling;

import java.io.FileWriter;
import java.io.IOException;

public class Welcome {
	
	public static void main(String[] args) {
		 
		try
		{
			FileWriter fw=new FileWriter("C:\\Users\\HP\\Desktop\\FileHandling\\Welcome.txt");
			for(int i=0;i<100;i++)
			{
				fw.write("\nWelcome to java");
			}
			fw.flush();
		}catch(IOException i)
		{
			i.printStackTrace();
		}
	}

}
