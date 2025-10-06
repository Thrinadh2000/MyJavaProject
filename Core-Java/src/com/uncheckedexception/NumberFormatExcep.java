package com.uncheckedexception;

public class NumberFormatExcep {

	public static void main(String[] args) {
		  try {
	            //int num = Integer.parseInt("ABC");
	            int num1 = Integer.parseInt("123");
	            
	            //System.out.println(num);
	            System.out.println(num1);
	        } catch (NumberFormatException e) {
	            System.out.println("Caught NumberFormatException: " + e.getMessage());
	        }
	}

}
