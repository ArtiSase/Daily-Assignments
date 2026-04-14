package com.Collection.ArrayList2;

import java.util.ArrayList;

public class Test2 {
	public static void main(String[] args) {
		
		Student s1=new Student();
		s1.setId(1);
		s1.setName("Arti");
		s1.setAddress("Pune");
		//Student as a Generic.
		ArrayList<Student> student=new ArrayList<Student>();
		student.add(s1);

		
		Student s2=new Student();
		s2.setId(2);
		s2.setName("Pooja");
		s2.setAddress("Mumbai");
		student.add(s2);

		//print data in one line.
		//System.out.println(student);
		
		//print data line by line
		for(int i=0;i<student.size();i++)
		{
			System.out.println(student.get(i));
		}
	}
	

}

//output
//Student [id=1, name=Arti, address=Pune]
//Student [id=2, name=Pooja, address=Mumbai]

