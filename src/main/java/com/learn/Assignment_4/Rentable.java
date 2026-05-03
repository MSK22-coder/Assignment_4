package com.learn.Assignment_4;


public interface Rentable {

	void calculateRent(int days);
	void displayDetails();

}

class Car implements Rentable{
	
	String brand;
	double dailyRent=1000;
	int days=0;
	double bill=0;
	public Car(String brand) {
		this.brand=brand;// TODO Auto-generated constructor stub
	}
	@Override
	public void calculateRent(int days) {
		 bill=days*dailyRent;
		 this.days=days;// TODO Auto-generated method stub
		
	}@Override
	public void displayDetails() {
		System.out.println("Car Brand: ");
		System.out.println("Total Rent for "+days+": ₹"+bill);// TODO Auto-generated method stub
		
	}
}

class Bike implements Rentable{
	
	String brand;
	double dailyRent=400;
	int days=0;
	double bill=0;
	public Bike(String brand) {
		this.brand=brand;// TODO Auto-generated constructor stub
	}
	@Override
	public void calculateRent(int days) {
		 bill=days*dailyRent;
		 this.days=days;// TODO Auto-generated method stub
		
	}@Override
	public void displayDetails() {
		System.out.println("Bike Brand: ");
		System.out.println("Total Rent for "+days+": ₹"+bill);// TODO Auto-generated method stub
		
	}
}

