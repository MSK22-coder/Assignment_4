package com.learn.Assignment_4;


public class RentVehicle {

	public static void main(String[] args) {
		
		Car c=new Car("Honda City");
		Bike b=new Bike("Royal Enfield");
		c.calculateRent(3);
		b.calculateRent(5);
		c.displayDetails();
		b.displayDetails();

	}

}
