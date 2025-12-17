package com.trainning.coreJava;

public class Operators {
    
    public static void main(String[] args) {
        
    // Arithmetic operators

         int a = 10, b = 5;
        // Addition
        System.out.println("a + b = " + (a + b)); 
        
        // Subtraction
        System.out.println("a - b = " + (a - b)); 
        
        // Multiplication
        System.out.println("a * b = " + (a * b));         
        // Division

        System.out.println("a / b = " + (a / b)); 
        
        // Modulus
        System.out.println("a % b = " + (a % b));

        int z = 5;
            ++z; // Increement 
        System.out.println(z);
            --z; // Decrement
        System.out.println(z); 


    // Asginement operators

    int c = 10;
        
        // Assign and add
        c += 5;
        System.out.println("a += 5: " + c); 
        
        // Assign and subtract
        c -= 3;
        System.out.println("a -= 3: " + c); 
        
        // Assign and multiply
        c *= 2;
        System.out.println("a *= 2: " + c); 
        
        // Assign and divide
        c /= 4;
        System.out.println("a /= 4: " + c); 
        
        // Assign and modulus
        c %= 5;
        System.out.println("a %= 5: " + c); 


    //Relational operators

          int A = 10, B = 5;
     
        
        System.out.println("A == B: " + (A == B)); 
        System.out.println("A != B: " + (A != B)); 
        System.out.println("A > B: " + (A > B));   
        System.out.println("A < B: " + (A < B));   
        System.out.println("A >= B: " + (A >= B));
        System.out.println("A <= B: " + (A <= B)); 

    //Logical operators

        Boolean x = true, y = false;
        
        System.out.println("x && y: " + (x && y)); 
        System.out.println("x || y: " + (x || y)); 
        System.out.println("!x: " + (!x)); 
        System.out.println("!y: " + (!y)); 
    }

    
}


