package com.threads;

public class ThreadPriority extends Thread 
{
	public void run() 
	{
        System.out.println(getName() + " priority: " + getPriority());
    }


}
