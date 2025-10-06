package com.collectionframework;
import java.util.*;

public class TreeMapExam {

	public static void main(String[] args) {
		
		TreeMap<Integer, String> map = new TreeMap<>();

        map.put(3, "Monkey");
        map.put(1, "Lion");
        map.put(2, "Tiger");

        System.out.println("TreeMap (sorted by key): " + map);

	}

}
