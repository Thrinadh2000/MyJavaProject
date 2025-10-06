package com.collectionframework;
import java.util.*;

public class StackExam {

	public static void main(String[] args) {
		
		Stack<String> stack = new Stack<>();

        stack.push("A");
        stack.push("B");
        stack.push("C");

        System.out.println("Stack: " + stack);
        System.out.println("Popped: " + stack.pop());
        System.out.println("After pop: " + stack);
	}

}
