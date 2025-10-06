package com.exceptionhandling;

public class FinallyExam {

	public static void main(String[] args) {
		
		try {
			int a = 10 / 2;
			System.out.println(a);
		}
		finally {
			System.out.println("This will always execute");
		}

	}

}
