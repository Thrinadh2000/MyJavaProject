package com.threads;
// When your class already extends another class: Java does not support multiple inheritance of classes. If your class needs to inherit functionalities from another class, implementing Runnable allows it to still define a task to be executed by a thread.
//For better code organization and reusability: Runnable separates the task (the run() method) from the thread that executes it. This promotes a cleaner architecture, as the task can be passed to different thread objects, thread pools, or other executors, making the code more flexible and reusable.
//When you want to share the same task instance among multiple threads: Multiple Thread objects can be created with the same Runnable instance, allowing them to execute the same task logic.
public class ThreadRunnMain {

	public static void main(String[] args) {
		Thread t1 = new Thread(new ThreadRunn(), "Thread-1");
        Thread t2 = new Thread(new ThreadRunn(), "Thread-2");

        t1.start();
        t2.start();
    	}

}
