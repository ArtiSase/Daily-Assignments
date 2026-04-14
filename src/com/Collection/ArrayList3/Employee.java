package com.Collection.ArrayList3;

public class Employee {
	
	private int id;
	private String name;
	private String dep;
	private double salary;
	private String gender;
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", dep=" + dep + ", salary=" + salary + ", gender=" + gender
				+ "]";
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDep() {
		return dep;
	}
	public void setDep(String dep) {
		this.dep = dep;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public Employee(int id, String name, String dep, double salary, String gender) {
		super();
		this.id = id;
		this.name = name;
		this.dep = dep;
		this.salary = salary;
		this.gender = gender;
	}
	
	

}
