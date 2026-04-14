package com.FileHandling;

import java.io.File;
import java.io.IOException;

public class PDFFile {
	
	public static void main(String[] args) {
		 
		File file=new File("C:\\Users\\HP\\Desktop\\FileHandling\\Emp.pdf");
		try
		{
		if(file.createNewFile())
		{
			System.out.println("file created.....");
		}
		else
		{
			System.out.println("File allready exists ");
			
		}
		}catch(IOException i)
		{
			System.out.println(i.getMessage());
		}
	}


}
