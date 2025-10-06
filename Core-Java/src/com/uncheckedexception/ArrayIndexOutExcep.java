package com.uncheckedexception;

public class ArrayIndexOutExcep {

	public static void main(String[] args) {
		try {
            int[] num = {1, 2, 3};
            System.out.println(num[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught ArrayIndexOutOfBoundsException: " + e.getMessage());
        }
    }

}
