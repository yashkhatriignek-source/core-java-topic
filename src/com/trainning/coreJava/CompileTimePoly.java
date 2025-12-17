package com.trainning.coreJava;

public class CompileTimePoly {
	
	// Compile-Time Polymorphism (Method Overloading) 
	public int addition(int x, int y) {
		return x + y;
		}
	
	public int addition(int x, int y, int z) {
		return x + y + z;
		}
	
	public double addition(Double x, Double y) {
		return x + y;
		}
	}
