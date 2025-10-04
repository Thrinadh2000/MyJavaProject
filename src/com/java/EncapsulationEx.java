package com.java;

public class EncapsulationEx {

	public static void main(String[] args) {
		
		BankAccount ba = new BankAccount();
		ba.setBalance(5000);
		System.out.println("Balance: " + ba.getBalance());

	}

}
