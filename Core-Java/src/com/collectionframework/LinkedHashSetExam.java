package com.collectionframework;
import java.util.*;

public class LinkedHashSetExam {

	public static void main(String[] args) {
		
		LinkedHashSet<String> set = new LinkedHashSet<>();

        set.add("Red");
        set.add("Blue");
        set.add("Green");
        set.add("Blue");

        System.out.println("LinkedHashSet (insertion order): " + set);
	}

}
