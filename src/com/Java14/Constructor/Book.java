package com.Java14.Constructor;

public class Book {
	
	int bookId;
	String bookName;
	String authorName;
	double bookPrice;
	
	Book(int bookId,String bookName,String authorName,double bookPrice)
	{
		this.bookId=bookId;
		this.bookName=bookName;
		this.authorName=authorName;
		this.bookPrice=bookPrice;
		
		show();
	}
	
	void show()
	{
		System.out.println(bookId);
		System.out.println(bookName);
		System.out.println(authorName);
		System.out.println(bookPrice);
		
		System.out.println("--------------------------------");
	}
	
	public static void main(String[] args) {
		
		//Anonymous object
		new Book(101,"Java programming","John Doe",499.99);
		
		new Book(102,"python programming","Jane Smith",699.99);
	}
	

}


//output
//101
//Java programming
//John Doe
//499.99
//--------------------------------
//102
//python programming
//Jane Smith
//699.99
//--------------------------------

