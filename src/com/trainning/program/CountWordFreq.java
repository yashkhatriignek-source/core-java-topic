package com.trainning.program;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class CountWordFreq {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a sentence: ");
		String str = sc.nextLine().toLowerCase();
		
	 	String[] words = str.split(" ");
	 
	 	HashMap<String, Integer> hashmap = new HashMap<String, Integer>();
	 	
	 	for (String word: words) {
			if (hashmap.containsKey(word)) {
				hashmap.put(word, hashmap.get(word)+1);
			} else {
				hashmap.put(word, 1);
			}
	 	}	
	 	System.out.println("Word Frequincy: ");
		for (Map.Entry<String, Integer> entry : hashmap.entrySet()) {
			System.out.println(entry.getKey() + "=" + entry.getValue());
		}
	}
}
