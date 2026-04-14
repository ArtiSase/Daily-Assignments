package com.FileHandling.F1;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import com.FileHandling.F2.Student;

// CRUD - Create , Read , Update , Delete
public class CRUD {    
 void createFile()
	{
		File file=new File("C:\\Users\\HP\\Desktop\\FileHandling\\stu.txt");
		
		try {
		if(file.createNewFile())
		{
			System.out.println("File created");
		}
		else
		{
			System.out.println("File allready exists");
		}
		}catch(IOException i)
		{
			System.out.println(i.getMessage());
		}
	}
	
	
	void writeData() 
	{
		Student [] students =new Student[3];
		
		Student s1=new Student();
		s1.setId(1);
		s1.setName("Arti");
		s1.setAddress("Pune");
		s1.setAge(18);
		
		Student s2=new Student();
		s2.setId(2);
		s2.setName("Pooja");
		s2.setAddress("Mumbai");
		s2.setAge(19);
		
		Student s3=new Student();
		s3.setId(3);
		s3.setName("Rutuja");
		s3.setAddress("Delhi");
		s3.setAge(20);
		
		students[0]=s1;
		students[1]=s2;
		students[2]=s3;
		FileWriter fw=null;
		try
		{
		fw=new FileWriter("C:\\Users\\HP\\Desktop\\FileHandling\\stu.txt");
		
		for(int i=0;i<students.length;i++)
		{
			
			fw.write("\n===========================================");;
			fw.write("\nId     :"+students[i].getId());
			fw.write("\nName   :"+students[i].getName());
			fw.write("\nAddress:"+students[i].getAddress());
			fw.write("\nAge    :"+students[i].getAge());
		
			
		}
		
		fw.flush();
		}catch(IOException i)
		{
			i.printStackTrace();
		}
		finally
		{
			try {
			fw.close();
			}catch(IOException i)
			{
				i.printStackTrace();
			}
		}
	}
	
	
	void readData()
	{
		try {
		FileReader fr=new FileReader("C:\\Users\\HP\\Desktop\\FileHandling\\stu.txt");
		//read() is give us to integer data only. it is used to read single character.print ascci value
		int data;
		while((data=fr.read()) !=-1) {
			System.out.println((char)data);
		}
		
		}catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		
		CRUD crud=new CRUD();
		crud.createFile();
		crud.writeData();
		crud.readData();
	}
	

}
