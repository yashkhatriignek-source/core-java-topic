package com.trainning.coreJava;

public class MainAbstraction {

	public static void main(String[] args) {
		
		//For abstract class 
		PigAnimal pigAnimal = new PigAnimal("Pig");
		pigAnimal.animalSound();
		
		//For interface
		MammalInt mammalInt = new MammalInt();
		mammalInt.eat();
		mammalInt.travel();
		mammalInt.noOfFegs();
		
	}
}
	





