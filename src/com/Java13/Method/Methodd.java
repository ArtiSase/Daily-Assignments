package com.Java13.Method;

public class Methodd {
	
	//method without parameter and without returnType.
	void add()
	{
		System.out.println("add method");
	}
	
	//method without returntype and with parameter. 
	void show(String name)  //==> passing parameter
	{
		System.out.println("Name  "+name);
	}
	
	
	//Method with returntype without parameter.
	int getNumber()
	{
		return 100;
	}
	
	
	//Method with parameter and with returnType.
	String getName(String name)
	{
		
		return name;
	}
	
	
	
	

	public static void main(String[] args) {
		
		Methodd m=new Methodd();
		
		m.add();       //we can call method multiple times. 
		
		
		m.show("Arti");   //give argument
		
		int x;
		x=m.getNumber();
		System.out.println(x);
		
		
		String s=m.getName("Pooja");
		System.out.println(s);
		
		
		
		

	}

	
}

//output
//add method
//Name  Arti
//100
//Pooja
