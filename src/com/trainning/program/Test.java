package com.trainning.program;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.trainning.coreJava.AccessModifire;

public class Test extends AccessModifire{

	
	public static void main(String[] args) {
		
		// Access to Protect modifier
		Test t1 = new Test();
		t1.printOne();
		
		String email = "test123@gmail.com";
		String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";

		 Pattern pattern = Pattern.compile(regex);
	     Matcher matcher = pattern.matcher(email);

	}
}
