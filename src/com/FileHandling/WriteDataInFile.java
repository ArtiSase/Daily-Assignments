package com.FileHandling;

import java.io.FileWriter;
import java.io.IOException;

public class WriteDataInFile {
	
	public static void main(String[] args) {
		
	try {
	
		//true is used if we have all data and don't override the data...
	FileWriter fw=new FileWriter("C:\\Users\\HP\\Desktop\\FileHandling\\student.txt",true);
	
	//used to write data 
	fw.write("\nI am Arti");
	
	//used to save data 
	fw.flush();
	
	}catch(IOException i)
	{
		i.printStackTrace();
	}

}
}
