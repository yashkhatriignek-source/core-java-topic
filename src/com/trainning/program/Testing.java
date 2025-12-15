package com.trainning.program;

public class Testing {

	public static void main(String[] args) {
		math m1 = new math() {
			public void sum(int a,int b) {
				System.out.println(a+b);
			}
		};
		
		m1.sum(10,12);
	}
	


	
	
}

class math{
	
	public void sum(int a, int b) {
		System.out.println("Sum is :" + a+b);
	}
}