package com.checkedexception;
import java.io.*;

public class FileNotFoundExceptionExam {

	public static void main(String[] args) {
	
		try {
			FileInputStream file = new FileInputStream("missing.txt");
			System.out.println(file);
        } catch (FileNotFoundException e) {
            System.out.println("Caught FileNotFoundException: " + e.getMessage());
        }
		
	}

}
