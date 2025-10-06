package com.collectionframework;
import java.util.*;

public class HashSetExam {

	public static void main(String[] args) {
		
		 HashSet<String> names = new HashSet<>();

	        names.add("Alice");
	        names.add("Bob");
	        names.add("Alice");
	        names.add("Charlie");

	        System.out.println("HashSet: " + names);

	}

}
