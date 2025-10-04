package com.java;

import java.util.ArrayList;

public class ArrayListEx {

	public static void main(String[] args) {
		
		ArrayList<String> list = new ArrayList<>();
		list.add("ABC");
		list.add("DEF");
		list.add("GHI");
		
		for(String a : list) {
			System.out.println(a);
		}

	}

}
