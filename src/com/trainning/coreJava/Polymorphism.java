package com.trainning.coreJava;

public class Polymorphism {
	
	
	public static void main(String[] args) {
		
		//Compile-Time Polymorphism
		CompileTimePoly p1 = new CompileTimePoly();
		System.out.println(p1.addition(12, 23));
		System.out.println(p1.addition(12.21, 32.23));
		System.out.println(p1.addition(10, 12, 30));
		
		//Run-Time Polymorphism
		Draw s1 = new squer();
		Draw s2 = new Rectangle();
		
		s1.draw();
		s2.draw();
		
	}
}	