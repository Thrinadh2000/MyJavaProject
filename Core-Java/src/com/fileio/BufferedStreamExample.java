package com.fileio;
import java.io.*;

public class BufferedStreamExample {

	public static void main(String[] args) {
		
		try {
         
            FileInputStream fileinput = new FileInputStream("C:\\Users\\thrin\\OneDrive\\Desktop\\info.txt");
            FileOutputStream fileoutput = new FileOutputStream("C:\\Users\\thrin\\OneDrive\\Desktop\\example1.txt");

            
            BufferedInputStream bufferinput = new BufferedInputStream(fileinput);
            BufferedOutputStream bufferoutput = new BufferedOutputStream(fileoutput);

           
            int data;
            while ((data = bufferinput.read()) != -1) {
                bufferoutput.write(data);
            }

          
            bufferinput.close();
            bufferoutput.close();

            System.out.println("File copied successfully using buffered streams!");
        } catch (IOException e) {
            e.printStackTrace();
        }
	}

}
