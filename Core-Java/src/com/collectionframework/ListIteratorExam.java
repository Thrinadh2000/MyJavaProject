package com.collectionframework;
import java.util.*;

public class ListIteratorExam {

	public static void main(String[] args) {
		 LinkedList<String> cars = new LinkedList<>();
	        cars.add("BMW");
	        cars.add("Audi");
	        cars.add("Tesla");

	        ListIterator<String> li = cars.listIterator();

	        System.out.println("Forward Traversal:");
	        while (li.hasNext()) {
	            System.out.println(li.next());
	        }

	        System.out.println("\nBackward Traversal:");
	        while (li.hasPrevious()) {
	            System.out.println(li.previous());
	        }

	}

}
