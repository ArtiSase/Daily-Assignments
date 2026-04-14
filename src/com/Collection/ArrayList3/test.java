package com.Collection.ArrayList3;

import java.util.ArrayList;

public class test {
	
	public static void main(String[] args) {
		
		Employee e1=new Employee(1,"Ram","IT",30000.00,"Male");
		Employee e2=new Employee(2,"sakshi","NonIT",70000.00,"feMale");
		Employee e3=new Employee(3,"aakash","sales",50000.00,"Male");
		Employee e4=new Employee(4,"Rani","HR",90000.00,"feMale");
		Employee e5=new Employee(5,"jay","IT",20000.00,"Male");

		ArrayList<Employee> e=new ArrayList<Employee>();
		e.add(e1);
		e.add(e2);
		e.add(e3);
		e.add(e4);
		e.add(e5);
		
		System.out.println(e);
		
		for(Employee em:e) 
		{
			
			if(em.getDep().equals("IT"))
			{
			
			System.out.println(em.getId());
			System.out.println(em.getName());
			System.out.println(em.getDep());
			System.out.println(em.getSalary());
			System.out.println(em.getGender());
			
			System.out.println("==========================");
			
			}
		}
		
		
	}

}


//output
//[Employee [id=1, name=Ram, dep=IT, salary=30000.0, gender=Male], Employee [id=2, name=sakshi, dep=NonIT, salary=70000.0, gender=feMale], Employee [id=3, name=aakash, dep=sales, salary=50000.0, gender=Male], Employee [id=4, name=Rani, dep=HR, salary=90000.0, gender=feMale], Employee [id=5, name=jay, dep=IT, salary=20000.0, gender=Male]]
//1
//Ram
//IT
//30000.0
//Male
//==========================
//5
//jay
//IT
//20000.0
//Male
//==========================
