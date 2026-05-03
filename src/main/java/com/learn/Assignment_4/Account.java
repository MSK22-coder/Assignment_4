package com.learn.Assignment_4;


public abstract class Account {
	public String accountNumber;
	public double balance;
	
	
	public Account(String accountNumber, double balance) {
		this.accountNumber = accountNumber;
		this.balance = balance;
	}

	abstract void calculateInterest(); 
	
	public void deposit(double amount) {
		balance+=amount;
	}
	
}

class SavingsAccount extends Account{

	public SavingsAccount(String accountNumber, double balance) {
		super(accountNumber, balance);
		// TODO Auto-generated constructor stub
	}
	@Override
	void calculateInterest() {
		double interest=0.04*balance;
		System.out.println("Savings Account Interest: "+interest);// TODO Auto-generated method stub
	}
	
}

class CurrentAccount extends Account{
	
	public CurrentAccount(String accountNumber, double balance) {
		super(accountNumber,balance);
	}
	void calculateInterest() {
		System.out.println("Current account Interest: 0.0");
	}
}
