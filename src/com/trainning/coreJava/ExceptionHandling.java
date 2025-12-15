package com.trainning.coreJava;

import java.nio.channels.Pipe.SourceChannel;

public class ExceptionHandling {
	
	
	public static void main(String[] args) {
		
		int[] a= {10,12,15};
		
		try {
			int ans= a[5];
			System.out.println(ans);
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println(e);
		}
		finally {
			System.out.println("Finally block executed..");
		}
	}
}
