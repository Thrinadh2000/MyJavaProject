package com.collectionframework;
import java.util.*;

public class TreeSetExam {

	public static void main(String[] args) {
		TreeSet<Integer> num = new TreeSet<>();

        num.add(50);
        num.add(10);
        num.add(40);
        num.add(20);
        //num.add(null);

        System.out.println("TreeSet (sorted): " + num);
        System.out.println("First element: " + num.first());
        System.out.println("Last element: " + num.last());
	}

}
