package com.java;

public class Car {
	
	String brand;
	int year;
	
	Car(String b, int y){
		this.brand = b;
		this.year = y;
	}
	
	void display() {
		System.out.println("Car: " + brand + ", Year: "+ year);
	}

}
