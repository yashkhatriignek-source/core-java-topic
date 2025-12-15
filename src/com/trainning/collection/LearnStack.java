package com.trainning.collection;

import java.util.Stack;

public class LearnStack {

	public static void main(String[] args) {
		
		// it's follow lifo rules 	
		
		  Stack<Integer> s1 = new Stack();
	        s1.push(1); // add element
	        s1.push(2);
	        s1.push(3);
	        s1.push(4);
	        s1.push(5);

	        System.out.println(s1);

	        s1.pop(); // last element is removed
	        System.out.println(s1);
	        System.out.println(s1.peek()); // get the (top)last element

	        // stack is extend to vector therefore all arraylist methods are used

	        Stack<Integer> s2 = new Stack<>();

	        s2.add(11);
	        s2.addLast(22);
	        s2.remove(1);

	}
}
