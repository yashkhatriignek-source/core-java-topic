package com.trainning.coreJava;

public class PigAnimal extends Animals {

	public PigAnimal(String name) {
		super(name);
	}
	@Override
	  public void animalSound() {
	    System.out.println("The pig says: wee wee");
	  }
	  
	  public void animalEat() {
		    System.out.println("The pig eating...");
	  }
}
