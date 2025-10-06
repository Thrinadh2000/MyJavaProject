package com.fileio;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ScannerFileRead {

	public static void main(String[] args) {
		
		try {
			File file = new File("C:\\Users\\thrin\\OneDrive\\Desktop\\example1.txt");
			Scanner sc = new Scanner(file);
			
			System.out.println("Reading using Scanner:");
			while(sc.hasNextLine()) {
				System.out.println(sc.nextLine());
			}
			sc.close();
		} catch(FileNotFoundException e) {
			System.out.println("File not found:" +e.getMessage());
		}
	}

}
