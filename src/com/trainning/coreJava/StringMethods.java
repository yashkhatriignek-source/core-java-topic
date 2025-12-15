package com.trainning.coreJava;

import java.util.Arrays;

public class StringMethods {

	// Creating by String literal
	String s1="Hello world";
	 
	// by new keyword
	String s2 = new String("Good morning");
	
	public static void main(String[] args) {
		
		// length method
		String txt = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		System.out.println(txt.length());
		
		//charAt method
		String myStr = "Hello";
		char result = myStr.charAt(1);
		System.out.println(result);
		

		//equals 
		String Str1 = "Hello";
		String Str2 = "Hello";
		String Str3 = "Another String";
		System.out.println(Str1.equals(Str2)); // Returns true
		System.out.println(Str1.equals(Str3)); // false
		
		// compareTo method
		String myStr1 = "Hello";
		String myStr2 = "Hello";
		System.out.println(myStr1.compareTo(myStr2));
		
		// Concat method
		String firstName = "Yash ";
		String lastName = "Khatri";
		System.out.println(firstName.concat(lastName));
		
		//Contains 
		String str = "Hello";
		System.out.println(str.contains("Hel"));// true
		
		//indexOf
		String myStr3 = "Hello planet earth, you are a great planet.";
		System.out.println(myStr3.indexOf("planet"));
		
		//subSequence 
		String myStr4 = "Hello, World!";
		System.out.println(myStr4.subSequence(7, 12));

		//toCharArray
		String s4 ="Khatri";
		char arr[]= s4.toCharArray();
		System.out.println("to char array = "+ Arrays.toString(arr));
		
		//convert to UpperCase and LowerCase 
		String str4 = "Hello World";
		System.out.println(str4.toUpperCase());
		System.out.println(str4.toLowerCase());
		
		// trim method
		String myStr5 = "       Hello World!       ";
		System.out.println(myStr5);
		System.out.println(myStr5.trim());
		
		//subString 
		String myString = "Hello, World!";
		System.out.println(myString.substring(7, 12));
		
		//split 
		String myString1 = "Split a string by spaces,and also punctuation.";
		String regex = "[, ]";
		String[] myArray = myString1.split(regex);
		for (String s : myArray) {
		  System.out.println(s);
		}
	}
}
