package com.uncheckedexception;

public class ArithmeticExcep {

	public static void main(String[] args) {
	
		try {
            int result = 10 / 0; 
            System.out.println(result);
           
        } catch (ArithmeticException e) {
            System.out.println("Caught ArithmeticException: " + e.getMessage());
        }
	}

}
