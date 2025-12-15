package com.trainning.coreJava;

public class Array {

	public static void main(String[] args) {
		
		// Creating and access array element by referring index number
		
		String[] cars = {"Volvo", "BMW", "Ford", "Audi"};
		System.out.println(cars[0]);
		
		
		//loop through access
		
		int[] numbers = {10, 20, 30, 40, 50};

		for (int i = 0; i < numbers.length; i++) {
		  System.out.println(numbers[i]);
		}

		// Multi-Dimensional Array
		
		int[][] myNumbers = {
			  {1, 4, 2},
			  {3, 6, 8} };
		System.out.println(myNumbers[1][2]);
	}
}
