package com.collectionframework;
import java.util.*;

public class MapIterationExam {

	public static void main(String[] args) {
		
		HashMap<Integer, String> map = new HashMap<>();
        map.put(10, "Red");
        map.put(20, "Green");
        map.put(30, "Blue");

        System.out.println("Using entrySet:");
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
	}

}
