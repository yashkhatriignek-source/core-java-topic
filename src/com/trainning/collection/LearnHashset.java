package com.trainning.collection;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class LearnHashset {

	public static void main(String[] args) {
			
		HashSet<Integer> h1 = new HashSet<Integer>();
		
	        h1.add(10);
	        h1.add(20);
	        h1.add(10); 
	        h1.add(30);
	        
	       System.out.println(h1.remove(20));
	       
	       System.out.println(h1.contains(10));
	       
	       System.out.println(h1.size());

	        System.out.println(h1);

	        //LinkedHashSet : you can get the data in insertion orders
	        Set<Integer> s2 = new LinkedHashSet<>();

	        s2.add(10);
	        s2.add(22);
	        s2.add(10);
	        s2.add(33);

	        System.out.println(s2);

	        //TreeSet: return the element in sorted order
	        Set<Integer> s3 = new TreeSet<>();
	        s3.add(10);
	        s3.add(15);
	        s3.add(8);	
	        s3.add(5);

	        System.out.println(s3);
	        System.out.println(s3.contains(8));
	}
}
