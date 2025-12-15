package com.trainning.collection;

import java.util.LinkedList;
import java.util.Vector;

public class LearnLinkedliSt {

	public static void main(String[] args) {
		
		LinkedList<Integer> link = new LinkedList<>();
	
		link.add(2);
		link.add(10);
		link.add(5);
		
		 link.addFirst(10);
	     link.addLast(45);
	     
	     System.out.println(link.getFirst());
	     System.out.println(link.getLast());
	     
	     link.removeFirst();
	     link.removeLast();
	     
	     for (Integer i : link) {
			System.out.println(i);
		}
	
	     //vector	
	     Vector<Integer> v1 = new Vector<>(12); // single counstructor to definde capacity

	     Vector<Integer> v2 = new Vector<>(5,3); // when element are more to 5 capacity then autometically 3 size is incresed
	}
}
