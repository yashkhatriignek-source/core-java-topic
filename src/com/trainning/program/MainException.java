package com.trainning.program;

import java.nio.charset.MalformedInputException;

public class MainException {

	public static void main(String[] args) {
	
		ExceptionProgram exceptionProgram = new ExceptionProgram();
		
		int[] arr= {12,23,25,10,55};
		
		try {
			int data = exceptionProgram.getData(arr, 5);	
			System.out.println(data);

		} catch (Exception e) {
			System.out.println("Index out of range");
		}
	
		//Custom Exception
		try {
			exceptionProgram.division(12, 2);	
		} catch (CustomException e) {
			System.out.println(e);
		}
	}
}
