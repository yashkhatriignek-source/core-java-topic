package com.trainning.LtsFeatures;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public class FunctionalInterface {

	public static void main(String[] args) {
	
		// Consumer Functional Interface
		
		List<Integer> numbers = Arrays.asList(12, 5, 8, 10, 15);

		Consumer<Integer> consumer = (n)-> System.out.println(n);
		numbers.forEach(consumer);
		
		//supplier Functional Interface
		
		Supplier<Integer> supplier = () -> (int)(Math.random()*10);
		
		List<Integer> randomNum = new ArrayList<Integer>();
		
		for (int i = 0; i <=10; i++) {
			randomNum.add(supplier.get());
		}	
		System.out.println(randomNum);
	
//		Function Functional Interface
		
		List<Integer> num= Arrays.asList(1,2,3,4,5,6,7,8);
		
		Function<Integer, Integer> squared = (value) -> value * value;
		
		List<Integer> SquaredNum = 
				num.stream().map(squared).toList();
		System.out.println(SquaredNum);
		
	}
}