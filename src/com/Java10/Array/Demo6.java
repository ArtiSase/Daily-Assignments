package com.Java10.Array;

public class Demo6 {
	
	public static void main(String[] args) {
		
        String names[] =new String[4];
		
		names[0]="Ram";
		names[1]="Shyam";
		names[2]="hari";
		names[3]="aakash";
		
    //	which type of data  rf : where is data from coming
		for(String str:names)
		{
			System.out.println(str);
		}
	}

}


//output
//Ram
//Shyam
//hari
//aakash

