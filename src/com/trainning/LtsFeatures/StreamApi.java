package com.trainning.LtsFeatures;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamApi {

	public static void main(String[] args) {

		List<Integer> number = Arrays.asList(2,5,8,9,12,15);
		
		Stream<Integer> s1 = number.stream();
		Stream<Integer> s2 = s1.filter(n -> n%2==0); // filter() is return boolean value
		Stream<Integer> s3 = s2.map(n->n*2); //map() is change individual element 
		int result = s3.reduce(0, (c,e)-> c+e); 
		System.out.println(result);
		
		List<Integer> data = number.stream()
				.filter(n -> !(n%2==0))
				.map(n->n*n).collect(Collectors.toList());
		
		data.forEach(n-> System.out.println(n)); // forEach() belong to stream class 
		
		// Parallel Stream
		List<String> color = Arrays.asList("red","Blue","Pink","green");
		color.parallelStream()
		.forEach(n->System.out.println(n));
	}
}