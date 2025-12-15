package com.trainning.coreJava;

public class nonPrimitiveDataType {
    
    public static void main(String[] args) {
        
    	//Non-primitie DataTypes
    	
        //String 
        String msg="Hello, world";
        String str = new String("Hello"); //Using new keyword
        System.out.println(msg);

        //Array 
        int[] numbers = {1, 2, 3, 4, 5};
        String[] names = {"Yash", "Bhargav", "Prem"};
        System.out.println(names[0]);

        // Object creation
        Dog myDog = new Dog();
        myDog.name = "Suzu";
        myDog.age = 3;
        myDog.bark();
        }
    }    

//Class DataType
class Dog {
    String name;
    int age;

    void bark() {
    System.out.println("Woof!");
    }
 }

