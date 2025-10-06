package com.uncheckedexception;

public class NullPointerExcep {

	public static void main(String[] args) {
		try {
            //String name = null;
            String na = "ABC";
            //System.out.println(name.length());
            System.out.println(na.length());
        } catch (NullPointerException e) {
            System.out.println("Caught NullPointerException: " + e.getMessage());
        }
	}

}
