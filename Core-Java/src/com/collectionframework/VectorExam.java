package com.collectionframework;
import java.util.*;


public class VectorExam {

	public static void main(String[] args) {
		
		Vector<Integer> numbers = new Vector<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        System.out.println("Vector elements: " + numbers);

        numbers.addElement(40);
        System.out.println("After adding 40: " + numbers);
		

	}

}
