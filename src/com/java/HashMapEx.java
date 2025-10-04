package com.java;

import java.util.HashMap;

public class HashMapEx {

	    public static void main(String[] args) {
	        HashMap<String, Integer> ages = new HashMap<>();
	        ages.put("Thrinadh", 25);
	        ages.put("Vishnu", 26);

	        System.out.println("Thrinadh's Age: " + ages.get("Thrinadh"));
	    }
	}