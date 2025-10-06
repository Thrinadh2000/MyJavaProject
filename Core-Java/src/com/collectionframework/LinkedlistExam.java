package com.collectionframework;
import java.util.*;

public class LinkedlistExam {

	public static void main(String[] args) {
		
		  LinkedList<String> cities = new LinkedList<>();

	        cities.add("Jersey City");
	        cities.add("Nashua");
	        cities.add("Boston");
	        cities.add(null);
	        cities.addFirst("Boston");
	        cities.addLast("Houston");

	        System.out.println("LinkedList: " + cities);

	        cities.removeFirst();
	        System.out.println("After removing first: " + cities);

	}

}
