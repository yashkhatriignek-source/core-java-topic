package com.trainning.coreJava;

abstract class Animals {

	String name;
	public Animals(String name) {
		this.name = name;
		System.out.println(name);
	}
	  // Abstract method 
	  public abstract void animalSound();
	  public abstract void animalEat();
	  
	  
	  // Regular method
	  public void sleep() {
	    System.out.println("Zzz");
	  }
}
