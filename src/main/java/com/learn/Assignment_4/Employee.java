package com.learn.Assignment_4;

public class Employee {
	
	private String name;
	public double salary;
	
	public Employee(String name, double salary) {
		this.name = name;
		this.salary = salary;
	}
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public double calculateBonus() {
		//System.out.println("Salary after adding bonus:");
		return (salary*0.05);
	}
	
	public void displayDetails() {
		System.out.println("Name: "+name);
		System.out.println("Salary: "+salary);
		System.out.println("Bonus: "+calculateBonus());
	}

}

class Manager extends Employee{
	
	Manager(String name,double salary){
		super(name,salary);
		//this.name=name;
		//this.salary=salary;
	}
	
	public double calculateBonus() {
		//System.out.println("Salary after adding bonus:");
		return (salary*0.1);
	}
}

class Developer extends Employee{

	public Developer(String name, double salary) {
		super(name, salary);
		// TODO Auto-generated constructor stub
	}
	
	public double calculateBonus() {
		//System.out.println("Salary after adding bonus:");
		return (salary*0.07);
	}

}
