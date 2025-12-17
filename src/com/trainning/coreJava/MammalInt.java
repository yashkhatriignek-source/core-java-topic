package com.trainning.coreJava;

public class MammalInt implements AnimalInterface{

	@Override
	public void eat() {
		 System.out.println("Mammal eats");
	}

	@Override
	public void travel() {
		System.out.println("Mammal travels");
		
	}
	public int noOfFegs() {
		return 0;
	}
}
