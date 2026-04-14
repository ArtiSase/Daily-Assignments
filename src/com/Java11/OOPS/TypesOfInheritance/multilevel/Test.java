package com.Java11.OOPS.TypesOfInheritance.multilevel;

public class Test {
	
	public static void main(String[] args) {
		
		Human human= new Human("Arti", 20, "Pune");
		human.show();
		
		System.out.println("=========================");
		
		Student student=new Student(101, 90.00, "Sakshi", 23, "Mumbai");
		student.showStudent();
		
		System.out.println("=========================");

		
		CollegeStudent clg=new CollegeStudent("DPR College", "2022", 12, 78.09, "Pooja", 20, "Delhi");
		clg.showClgData();
	}
	

}


//output
//Name :Arti
//Age  :20
//Address :Pune
//=========================
//ID :101
//Marks :90.0
//Name :Sakshi
//Age  :23
//Address :Mumbai
//=========================
//ClgName : DPR College
//Year    : 2022
//Name :Pooja
//Age  :20
//Address :Delhi
//ID :12
//Marks :78.09
//Name :Pooja
//Age  :20
//Address :Delhi
