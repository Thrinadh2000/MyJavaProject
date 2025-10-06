package com.fileio;
import java.io.File;
import java.io.IOException;

public class FileInfoExam {

	public static void main(String[] args) {
	
		try {
			File file = new File("C:\\Users\\thrin\\OneDrive\\Desktop\\info.txt");
			if(file.createNewFile()) {
				System.out.println("File created:" + file.getName());
			}
			else {
				System.out.println("File already exists");
			}
			
			System.out.println("Absolute Path:" + file.getAbsolutePath());
			System.out.println("Writable:" + file.canWrite());
			System.out.println("Redable:" + file.canRead());
			System.out.println("File Size:" + file.length() + "bytes");
		} catch(IOException e) {
			System.out.println("Error Occurred:" +e.getMessage());
		}
	
	
	}

}
