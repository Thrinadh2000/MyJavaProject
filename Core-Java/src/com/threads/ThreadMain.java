package com.threads;
/*
 When your class does not need to extend any other class: If your class's primary purpose is to be a thread and it doesn't require inheritance from any other class, extending Thread is a straightforward way to achieve this.
When you need to override other Thread class methods: In rare scenarios where you need to customize or override methods other than run() in the Thread class (e.g., interrupt()), extending Thread might be necessary. However, this is generally discouraged in modern Java programming. 
 */
public class ThreadMain {

	public static void main(String[] args) {
		 MyThread t1 = new MyThread();
	     MyThread t2 = new MyThread();

	        t1.setName("Thread-A");
	        t2.setName("Thread-B");

	        t1.start(); 
	        t2.start();

	        System.out.println("Main thread finished.");
	    }
	}

