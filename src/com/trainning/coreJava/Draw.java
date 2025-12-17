package com.trainning.coreJava;

//Run-Time Polymorphism(Method OverRiding)

public class Draw {
	void draw(){
		System.out.println("Drawing Shape");
		}
	}

class squer extends Draw{
	@Override
	void draw() {
		System.out.println("Drawing squer");
		}
	}	
class Rectangle extends Draw{
	@Override
	void draw() {
		System.out.println("Drawing Rectangle");
		}
	}
