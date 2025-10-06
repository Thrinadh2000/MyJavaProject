package com.threads;

public class ThreadSleepMain {

	public static void main(String[] args) {
		ThreadSleep t1 = new ThreadSleep();
        t1.setName("SleepyThread");
        t1.start();
	}

}
