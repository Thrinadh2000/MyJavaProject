package com.threads;

public class ThreadJoin extends Thread
{
	public void run() 
	{
        for (int i = 1; i <= 5; i++) 
        {
            System.out.println(getName() + " running " + i);
            try 
            {
                Thread.sleep(500);
            } 
            catch (InterruptedException e) 
            {
                e.printStackTrace();
            }
        }
    }
}
