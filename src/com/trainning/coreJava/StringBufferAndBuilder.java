package com.trainning.coreJava;

public class StringBufferAndBuilder {

		public static void main(String[] args) {
			
			 // it's mutable
	        StringBuilder sb = new StringBuilder("Hello");
	        sb.append(" World");
	        System.out.println(sb);
	        
	        // it's mutable but thread safe
	        StringBuffer sb1 = new StringBuffer("Hello");
	        sb.append(" World");
	        System.out.println(sb1);     
	        }
}
