package com.checkedexception;

public class ClassNotFoundExam {

	public static void main(String[] args) {
		try {
            Class.forName("com.threads.MyExample"); 
          
        } catch (ClassNotFoundException e) {
            System.out.println("Caught ClassNotFoundException: " + e.getMessage());
        }
	}

}
