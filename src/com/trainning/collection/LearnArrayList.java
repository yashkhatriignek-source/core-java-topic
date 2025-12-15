package com.trainning.collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class LearnArrayList {

	public static void main(String[] args) {
		
		ArrayList<Integer> arrayist = new ArrayList<>();
		
		// Methods of arraylist
		arrayist.add(2);
		arrayist.add(10);
		arrayist.add(5);
		arrayist.add(8);
		
		for (Integer i : arrayist) {
			System.out.println(i);
		}
		
//		int a = arrayist.get(2);
//		System.out.println(a);
		
//		System.out.println(arrayist.size());
		
//		System.out.println(arrayist.contains(2));
		
//		arrayist.remove(1);  
		
		arrayist.add(2, 12);
//		for (Integer i : arrayist) {
//			System.out.println(i);
//		}
		
//		arrayist.set(2, 15); //replace the element in defined index

        List<Integer> list = new ArrayList<>();
        list.add(3);
        list.add(1);

        list.addAll(arrayist); // add the another list but add in end

        
        list.sort(null); // sort the element in ascending order
        
        for (int l: list) {
            System.out.println(l);
        }
        
      //--- add the array element in list
        String[] array = {"apple","orange","mango"};
        List<String> list2 = Arrays.asList(array);
        System.out.println(list2);
		
	}
	
	
}
