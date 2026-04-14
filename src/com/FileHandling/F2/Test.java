package com.FileHandling.F2;

public class Test {
	public static void main(String[] args) {
		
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
		
		
		//Array of student
		Student [] students =new Student[3];
		
		students[0]=s1;
		students[1]=s2;
		students[2]=s3;
		
		for(int i=0;i<students.length;i++)
		{
			System.out.println(students[i].getId());
			System.out.println(students[i].getName());
			System.out.println(students[i].getAddress());
			System.out.println(students[i].getAge());
			
			System.out.println("-------------------------------------");
		}
		
		
		
	}

}
