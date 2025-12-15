package com.trainning.collection;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class OrderHashMap {

	public static void main(String[] args) {
		
		
		//Automatically Sort by keys natural ordering using TreeMap
	
		Map<Integer,String> map = new TreeMap<>(); 
		
		map.put(8, "Eight");
		map.put(5, "Five");
		map.put(10, "ten");
		
		System.out.println(map);

		//custom ordering using comparator 
		
		Map<Integer,String> sortmap = new TreeMap<>((a,b)-> b-a);
		sortmap.putAll(map);
		System.out.println(sortmap);
		
		
		//Sorting hashMap by Key or Value
		Map<Integer,String> keymap = new HashMap<>();
		keymap.put(5,"Apple");
		keymap.put(8,"Banana");
		keymap.put(10,"Orange");
		keymap.put(3,"Chery");
		
		//sort the map by key 
		List<Map.Entry<Integer,String>> entrylist = new ArrayList<>(keymap.entrySet());
		entrylist.sort(Map.Entry.comparingByKey());
		
		//Convert the sorted list back to a LinkedHashMap to preserve order
		Map<Integer,String> sortedmap = new LinkedHashMap<>();
		for (Map.Entry<Integer,String> entry : entrylist) {	
			sortedmap.put(entry.getKey(), entry.getValue());
		}
		System.out.println(sortedmap);
	}
}
