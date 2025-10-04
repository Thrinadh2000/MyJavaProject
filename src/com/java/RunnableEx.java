package com.java;

public class RunnableEx {

	public static void main(String[] args) {
		
		Thread t = new Thread(new MyRunnableEx());
		t.start();

	}

}
