package com.java;

import java.util.Scanner;

public class ForLoop {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	
	System.out.println("Enter a Number:");
	int num = sc.nextInt();
		//int num =10;
	
		for(int i=0; i <= num; i++) {
			System.out.println(+i);
		}
		sc.close();
	}

}
