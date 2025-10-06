package com.threads;

public class ThreadRunn implements Runnable{

	public void run() 
	{	
		for (int i = 1; i <= 5; i++) 
		{
			System.out.println(Thread.currentThread().getName() + " is running iteration " + i);
        }
    }
}
