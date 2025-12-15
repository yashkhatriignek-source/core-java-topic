package com.trainning.coreJava;

import java.util.Arrays;
import java.util.List;

public class Loops {

	public static void main(String[] args) {
		
	//For loop
		int sum = 0;
		for (int i = 1; i <= 5; i++) {
		  sum = sum + i;
		}
		System.out.println("Sum is " + sum);

	//While loop	
		int x = 10;

	      while( x < 20 ) {
	         System.out.print("value of x : " + x );
	         x++;
	         System.out.print("\n");
	      }
	      
	// Do-while loop
	      int a = 10;
	      do {
	         System.out.print("value of x : " + a );
	         a++;
	         System.out.print("\n");
	      }while( a < 20 );
	      
	      
	 // For-each loop  
	      List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50);

	      for(Integer n : numbers ) {
	         System.out.println( n +", ");
	      }
	      
	      
	  // Break Statement
	      
	      int z = 10;

	      while( z < 20 ) {
	         if(z == 15){
	            break;		 
	         }	     
	         System.out.println("value of x : " + z );
	         z++;
	      }
	      
	   //continue Statement
	      
	      int b = 10;

	      while( b < 20 ) {
	         b++;
	         if(b == 15){
	            continue;		 
	         }   
	         System.out.println("value of b : " + b );
	      }
	      
	   }
	
		
}
