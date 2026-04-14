package com.FileHandling;

import java.io.FileWriter;
import java.io.IOException;

public class WriteData2 {

	int id = 101;
	String name = "Arti";
	String address = "Pune";

	public static void main(String[] args) {
		WriteData2 wd = new WriteData2();
		try {

			FileWriter fw = new FileWriter("C:\\Users\\HP\\Desktop\\FileHandling\\emp.txt");
			fw.write("\nId    :" + wd.id);
			fw.write("\nname  :" + wd.name);
			fw.write("\nAddress:" + wd.address);

			fw.flush();

		} catch (IOException i) {
			i.printStackTrace();
		}

	}

}
