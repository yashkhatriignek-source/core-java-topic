package com.trainning.coreJava;

public class ObjAndClass {
	
	public static void main(String[] args) {
		
		//Create object
		Animal animal = new Animal();
		Animal animal2 = new Animal();
	
		System.out.println(animal.leg);
		
		Animal.Brak(); // called method
		animal.showName("Dog");
		System.out.println(animal.showAge(5));
	}
}

	// Create class
class Animal{
	int leg=4;	
		
	// create Methods(Functions)		
	 public static void Brak() {
		    System.out.println("Barking...!");
	 }
	 public void showName(String name) {
		 System.out.println("Animal name is " + name);
	 }
	 public int showAge(int age) {	 
		 return age;
	 }	
}
	