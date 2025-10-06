package com.collectionframework;
import java.util.*;

public class ArrayListExam {

	public static void main(String[] args) {

		 ArrayList<String> fruits = new ArrayList<>();

	        fruits.add("Apple");
	        fruits.add("Banana");
	        fruits.add("Mango");
	        fruits.add("Banana");

	        System.out.println("ArrayList: " + fruits);
	        System.out.println("Element at index 2: " + fruits.get(2));

	        fruits.remove("Banana"); 
	        System.out.println("After removal: " + fruits);

	        System.out.println("Size of list: " + fruits.size());
	}

}
