package com.Java14.Constructor;

public class Product {
	int productId;
	String productName;
	double productPrice;
	int productQuantity;

	Product(int productId,String productName,double productPrice,int productQuantity)
	{
		this.productId=productId;
		this.productName=productName;
		this.productPrice=productPrice;
		this.productQuantity=productQuantity;
		
		show();
	}
	
	//Copy Constructor
	Product(Product p)
	{
		this.productId=p.productId;
		this.productName=p.productName;
		this.productPrice=p.productPrice;
		this.productQuantity=p.productQuantity;
	}
	void show()
	{
		System.out.println("product id: " +productId);
		System.out.println("product Name: "+productName);
		System.out.println("product price: "+productPrice);
		System.out.println("product Quantity: "+productQuantity);
		
		System.out.println("==========================================");
	}
	
	public static void main(String[] args) {
		
		Product p1=new Product(101,"Tab",4000.00,3);
		p1.show();
		Product p2=new Product(101,"SmartPhone",50000.00,5);
		p2.show();
		Product p3=new Product(102,"Laptop",70000.00,9);
		p3.show();
		Product p4=new Product(p1);
        p4.show();
		
	}

}
