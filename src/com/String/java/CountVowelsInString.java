package com.String.java;

public class CountVowelsInString {

	public static void main(String[] args) {
		
		String str="Maharastra";
		char c[]=str.toCharArray();
		
		int count=0;
		for(int i=0;i<c.length;i++)
		{
			if(c[i]=='a' || c[i]=='e' || c[i]=='i' || c[i]=='o' || c[i]=='u')
			{
				count ++;
				
			}
				
		}
		
		System.out.println("Total Vowels are :"+count);
		
		
	}
}

//output
//Total Vowels are :4

