package com.threads;
//makes current thread wait until another thread completes execution.
//main waits until t1 completes
public class ThreadJoinMain {

	public static void main(String[] args) throws InterruptedException {
        ThreadJoin t1 = new ThreadJoin();
        ThreadJoin t2 = new ThreadJoin();

        t1.setName("Thread-1");
        t2.setName("Thread-2");

        t1.start();
        t1.join(); 

        t2.start();
        t2.join();

        System.out.println("All threads finished.");
	}

}
