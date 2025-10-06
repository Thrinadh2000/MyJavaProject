package com.checkedexception;
import java.io.*; 

public class IOExceptionExam {

	public static void main(String[] args) {
		 try {
	            FileReader file = new FileReader("demo.txt"); 
	            file.read();
	            file.close();
	        } catch (IOException e) {
	            System.out.println("Caught IOException: " + e.getMessage());
	        }

	       // System.out.println("Program ended normally.");
	}

}
