package com.java;

public class CompileTimePolyEx {

	public static void main(String[] args) {
		
		Calculator cal = new Calculator();
		
		System.out.println("Sum of 2 numbers:" + cal.add(5, 5));
		System.out.println("Sum of 3 numbers:" + cal.add(8, 6, 4));
		System.out.println("Sum of doubles: " + cal.add(12.5, 7.5));
	}

}
