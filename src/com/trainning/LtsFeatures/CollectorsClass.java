package com.trainning.LtsFeatures;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class CollectorsClass {

	public static void main(String[] args) {
		
		List<Integer> number = Arrays.asList(20,5,8,9,12,17);
		
		//Store in List
		List<Integer> num = number.stream()
				.filter(n -> !(n%2==0))
				.map(n->n*n).collect(Collectors.toList());
		num.forEach(n-> System.out.println(n));

		//Store in Set
		Set<Integer> data = number.stream()
				.filter(n -> n%2==0)
				.map(n->n*2).collect(Collectors.toSet());
		data.forEach(n-> System.out.println(n));
	
		//Counting element
		Long ans = number.stream()
		.filter(n -> n%2==0)
		.collect(Collectors.counting());
		System.out.println("Total count of element: "+ans);
		
		// find a minimum value
		Integer result =number.stream()
		.collect(Collectors.minBy(Comparator.naturalOrder())).get();
		System.out.println("Minimum value: "+result);
	}
}
