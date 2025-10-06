package com.collectionframework;
import java.util.*;


public class IteratorExam {

	public static void main(String[] args) {
		
		ArrayList<String> items = new ArrayList<>();
        items.add("Pen");
        items.add("Pencil");
        items.add("Book");
        
        Iterator<String> itr = items.iterator();
        
        System.out.println("Using Iterator:");
        while(itr.hasNext()) {
        	String value = itr.next();
        	System.out.println(value);
        	if(value.equals("Pencil")) {
        		itr.remove();
        	}
        }
        System.out.println("After removal:" + items);
	}

}
