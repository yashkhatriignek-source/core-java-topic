package com.trainning.collection;
import java.util.HashMap;
import java.util.Map;

public class LearnHashMap {

	public static void main(String[] args) {
		
		HashMap<Integer,String> map = new HashMap<>();
		
		map.put(101, "Yash");
		map.put(102, "Parth");
		map.put(103, "bhargav");
		map.put(104, "prem");
		
		System.out.println(map);
		
		System.out.println(map.get(102)); // get the element by key
		map.remove(103); // by key
		
		// get only keys
		for (Integer i : map.keySet()) {
			System.out.println(i);
		}
		//get values
		for(String s: map.values()) {
			System.out.println(s);
		}
		// Print keys and values
		for (Integer i : map.keySet()) {
		  System.out.println("key: " + i + " value: " + map.get(i));
		}
	}
}	
