package com.exceptionhandling;

public class ThrowThrowsMain {

	public static void main(String[] args) {
		 
		try {
			new ThrowThrowsExam().checkAge(17);
		} catch(Exception e) {
			System.out.println("Caugth Exception: " +e.getMessage());
		}

	}

}
