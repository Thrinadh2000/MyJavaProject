package com.collectionframework;
import java.util.*;

public class PriorityQueueExam {

	public static void main(String[] args) {
		
		PriorityQueue<Integer> pq = new PriorityQueue<>();

        pq.add(40);
        pq.add(10);
        pq.add(30);
        pq.add(20);

        System.out.println("PriorityQueue: " + pq);
        System.out.println("Removed smallest: " + pq.poll());
        System.out.println("After poll: " + pq);
	}

}
