package com.fileio;
import java.io.FileWriter;
import java.io.IOException;


public class FileWriterExam {

	public static void main(String[] args) {
		try 
		{
			
			FileWriter writer = new FileWriter("C:\\Users\\thrin\\OneDrive\\Desktop\\example1.txt", true);
			writer.write("Hello, This is FileWriter in IOException with appending");
			writer.close();
			System.out.println("Successfully wrote to the file");
		}
		catch(IOException e) {
			System.out.println("An error occurred:" + e.getMessage());
		 
		
		}
	}

}
