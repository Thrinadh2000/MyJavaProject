package com.collectionframework;
import java.util.*;

public class LinkedHashMapExam {

	public static void main(String[] args) {
		
		LinkedHashMap<Integer, String> map = new LinkedHashMap<>();

        map.put(101, "Apple");
        map.put(102, "Banana");
        map.put(103, "Cherry");

        System.out.println("LinkedHashMap (insertion order): " + map);
	}

}
