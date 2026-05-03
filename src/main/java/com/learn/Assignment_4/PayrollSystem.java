package com.learn.Assignment_4;


public class PayrollSystem {

	public static void main(String[] args) {
		
		Employee e=new Manager("Ram",20000);
		System.out.println(e.calculateBonus());
		
		Employee e1=new Developer("Laxman",15000);
		System.out.println(e1.calculateBonus());
		
		Employee e2=new Employee("Ravi",10000);
		System.out.println(e2.calculateBonus());
	
		System.out.println("Manager Details:");
		e.displayDetails();
		
		System.out.println("Developer Details:");
		e1.displayDetails();
		
		System.out.println("Employee Details:");
		e2.displayDetails();
		
		Manager m=new Manager("Sam",30000);
		m.displayDetails();

	}

}
