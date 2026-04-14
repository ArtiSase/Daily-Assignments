package com.FileHandling;

import java.io.FileWriter;
import java.io.IOException;

public class MultObjInfo {
	int id ;
	String name;
	String address;
	
	public static void main(String[] args) {
		MultObjInfo m1=new MultObjInfo();
		m1.id=1;
		m1.name="Arti";
		m1.address="pune";
		
		MultObjInfo m2=new MultObjInfo();
		m2.id=1;
		m2.name="Arti";
		m2.address="pune";
		
		MultObjInfo m3=new MultObjInfo();
		m3.id=1;
		m3.name="Arti";
		m3.address="pune";
		
		try
		{
			FileWriter fw = new FileWriter("C:\\Users\\HP\\Desktop\\FileHandling\\emp.txt",true);
			fw.write("\nId    :" + m1.id);
			fw.write("\nname  :" + m1.name);
			fw.write("\nAddress:" + m1.address);
			
			fw.write("\n========================================\n");
			
			fw.write("\nId    :" + m2.id);
			fw.write("\nname  :" + m2.name);
			fw.write("\nAddress:" + m2.address);
			
			fw.write("\n========================================\n");

			fw.write("\nId    :" + m3.id);
			fw.write("\nname  :" + m3.name);
			fw.write("\nAddress:" + m3.address);
			

			fw.flush();
			
		}catch(IOException i)
		{
			i.printStackTrace();
		}
		
		
		
		

	}

}
