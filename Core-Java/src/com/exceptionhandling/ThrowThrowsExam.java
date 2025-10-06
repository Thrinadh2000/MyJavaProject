package com.exceptionhandling;

public class ThrowThrowsExam {

	void checkAge(int age) throws Exception {
		if(age < 18) {
			throw new Exception("Age must be 18 or above");
		}
		else {
			System.out.println("You are eligible to vote");
		}
	}
}
