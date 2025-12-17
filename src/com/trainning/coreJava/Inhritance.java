package com.trainning.coreJava;

import java.nio.channels.Pipe.SourceChannel;

public class Inhritance {

	public static void main(String[] args) {
		
		Vehicle vehicle = new Vehicle();
		Car c1 = new Car();
		c1.honk();
		c1.showBrand();

		Three t = new Three();
		t.printOne();
	}
}	
	//Single level inheritance
    class Vehicle {
		protected String brand = "Ford";       
		public void honk() {
			System.out.println("Tuut, tuut!");
		}
	}	
	class Car extends Vehicle{
		public String modelName = "Mustang";
		public void showBrand() {
			System.out.println(brand);
		}
	}
	
	// multilevel inheritance
	 class One {
		  public void printOne() {
		    System.out.println("printOne() method of One class.");
		  }
		}

	 class Two extends One {
		  public void printTwo() {
		    System.out.println("printTwo() method of Two class.");
		  }
		}
		class Three extends Two {
			  public void printThree() {
			    System.out.println("printThre() method of Three class.");
			  }
		}
		
		//Hierarchical Inheritance
		
	 class A {
		 public void printOne() {
			 System.out.println("printOne() method of One class.");
			 }
		 }
	 class B extends A {
		 public void printTwo() {
			 System.out.println("printTwo() method of Two class.");
			 }
		 }
	 class C extends A {
		 public void printThree() {
			 System.out.println("printThre() method of Three class.");
			 }
		 }
		
		
			


