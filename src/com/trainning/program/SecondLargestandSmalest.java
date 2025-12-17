package com.trainning.program;

import java.util.Iterator;

public class SecondLargestandSmalest {

	public static void main(String[] args) {
		
		int[] number = {5,8,33,12,45,2,15,4,22};
		
		int largest = Integer.MIN_VALUE;
		int secondLarg = Integer.MIN_VALUE;
		
		int smallest = Integer.MAX_VALUE;
		int secondSmall = Integer.MAX_VALUE;
		
		for (int num : number) {
			
			//find second largest
			if(num > largest) {
			secondLarg = largest;
			largest=num;
			}else if (num > secondLarg && num != secondLarg) {
				secondLarg = num;
			}
			//find second smallest
			if(num < smallest){
				secondSmall = smallest;
				smallest=num;
			}else if (num < secondSmall && num != secondSmall) {
				secondSmall = num;
			}
		}
		System.out.println("Largest number: " + largest);
		System.out.println("Second Largest number: " + secondLarg);
		System.out.println("Smallest number: " + smallest);
		System.out.println("Second Smallest number: " + secondSmall);
	}
}
