package com.java;

public class MethodsExam {
	
	public static int addNumbers(int a, int b) 
	{
		return a + b;
	}
	public static int subNumbers(int a, int b) 
	{
		return a - b;
	}

	public static void main(String[] args) {
		
		int res1 = addNumbers(10,5);
		int res2 = subNumbers(10,6);
		System.out.println("Sum is:" +res1);
		System.out.println("Sum is:" +res2);
	}

}
