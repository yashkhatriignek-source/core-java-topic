package com.trainning.coreJava;

public class ControlStatement {

	public static void main(String[] args) {
		
		
		//if-else statement
		 int b = 30;

	      if( b < 20 ) {
	         System.out.println("This is if statement");
	      }else {
	         System.out.println("This is else statement");
	      }
	      
	     //if else if statement
	      int a = 30;
	      if( a == 10 ) {
	         System.out.println("Value of a is 10");
	      }else if( a == 20 ) {
	         System.out.println("Value of a is 20");
	      }else if( a == 30 ) {
	         System.out.println("Value of a is 30");
	      }else {
	         System.out.println("This is else statement");
	      }
	      
	      //Nested if..else statement
	      
	      int x = 40, y = 20, z = 30;

	        if(x >= y) {
	            if(x >= z)
	                System.out.println(x + " is the largest.");
	            else
	                System.out.println(z + " is the largest.");
	        } else {
	            if(y >= z)
	                System.out.println(y + " is the largest.");
	            else
	                System.out.println(z + " is the largest.");
	        }
	      
	        
	      //Switch statement
	        
	        char grade = 'B';

	        switch(grade) {
	           case 'A' :
	              System.out.println("Excellent!"); 
	              break;
	           case 'B' :
	              System.out.println("Well done");
	              break;
	           case 'C' :
	              System.out.println("You passed");
	           case 'D' :
	              System.out.println("Better try again");
	              break;
	           default :
	              System.out.println("Invalid grade");
	        }
	        System.out.println("Your grade is " + grade);
	 }
	
}

