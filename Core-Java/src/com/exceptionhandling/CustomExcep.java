package com.exceptionhandling;

public class CustomExcep {

	static void checkMarks(int marks) throws MyException {
        if (marks < 35) {
            throw new MyException("Failed! Marks below 35.");
        } else {
            System.out.println("Passed successfully!");
        }
	}
	
	 public static void main(String[] args) {
	        try {
	            checkMarks(20);
	        } catch (MyException e) {
	            System.out.println("Caught custom exception: " + e.getMessage());
	        }
	    }
	
}
