package com.fileio;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FileReadExam {

	public static void main(String[] args) {
		try {
			BufferedReader reader = new BufferedReader(new FileReader("C:\\Users\\thrin\\OneDrive\\Desktop\\example1.txt"));
			String line;
			System.out.println("File Content:");
			while ((line = reader.readLine()) != null) {
				System.out.println(line);
			}
			reader.close();
		} catch(IOException e) {
			System.out.println("Error reading file:" +e.getMessage());
		}
		
	}

}
