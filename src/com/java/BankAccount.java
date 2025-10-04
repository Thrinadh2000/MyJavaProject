package com.java;

public class BankAccount {

	private double balance;

	public double getBalance() {
		return balance;
	}

	public void setBalance(double amount) {
		
		if(amount > 0) {
			this.balance = amount;
		}
		
	}
	
	
	
}
