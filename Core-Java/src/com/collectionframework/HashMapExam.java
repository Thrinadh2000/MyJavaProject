package com.collectionframework;
import java.util.*;

public class HashMapExam {

	public static void main(String[] args) {
		 HashMap<Integer, String> map = new HashMap<>();

	        map.put(1, "file i/o");
	        map.put(2, "exception handling");
	        map.put(3, "collection frameworks");

	        System.out.println("HashMap: " + map);
	        System.out.println("Value for key 2: " + map.get(2));

	        map.remove(3);
	        System.out.println("After removal: " + map);
	}

}
