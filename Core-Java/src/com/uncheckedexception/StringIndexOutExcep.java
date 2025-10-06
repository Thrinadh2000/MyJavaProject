package com.uncheckedexception;

public class StringIndexOutExcep {

	public static void main(String[] args) {
		
		try {
            //String text = "Java Example";
            String text1 = "Hello";
            //System.out.println(text.charAt(15)); 
            System.out.println(text1.charAt(7));
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("Caught StringIndexOutOfBoundsException: " + e.getMessage());
        }
	}

}
