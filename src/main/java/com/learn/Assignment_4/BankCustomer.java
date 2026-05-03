package com.learn.Assignment_4;

public class BankCustomer {

	public static void main(String[] args) {
		
		SavingsAccount s=new SavingsAccount("acc111",5000);
		s.deposit(5000);
		s.calculateInterest();
		
		CurrentAccount c=new CurrentAccount("acc123",2000);
		c.deposit(1000);
		c.calculateInterest();

	}

}
