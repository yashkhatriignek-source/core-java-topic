package com.trainning.program;

import java.util.Scanner;

public class CheckPalindromProg {
	public static void main(String[] args) {
	
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number : ");
		int num = sc.nextInt();
		
		int orignalNum = num;
		int reversed = 0;
		
		while (num!=0) {
		 int digit = num % 10;
		 reversed = reversed * 10+digit; 
		 num =num/10;
		}
				
		System.out.println("Reversed Number: "+reversed);
		
		if (orignalNum == reversed) {
			System.out.println(reversed+ "is a palindrome number" );
		}else {
			System.out.println(reversed+ "is not a palindrome number" );
		}
	}	
}
