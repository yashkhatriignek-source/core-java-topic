package com.trainning.program;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Regex {
	
	public static void main(String[] args) {
	
		String text = "Hello, My email address is yash.khatri@gmail.com " + 
						"and phone contact no is 9323458940";
		String emailRegex = "[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}";
		String phoneRegex = "\\b\\d{10}\\b";
		
		Pattern emailPattern = Pattern.compile(emailRegex);
		Pattern phonePattern = Pattern.compile(phoneRegex);
	
		Matcher emailMatcher = emailPattern.matcher(text);
		Matcher phoneMatcher = phonePattern.matcher(text);
	
		System.out.println("text : " + text);
		System.out.println("Email found : ");
		while (emailMatcher.find()) {
			System.out.println(emailMatcher.group());	
		}
		System.out.println("Phone number found : ");
		while(phoneMatcher.find()) {
			System.out.println(phoneMatcher.group());
		}
	
	}
}
