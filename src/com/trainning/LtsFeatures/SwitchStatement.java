package com.trainning.LtsFeatures;

public class SwitchStatement {

	public static void main(String[] args) {
		
		String day = "Sunday";
		
		switch(day) {
			case "Monday","Tuasday","Wednesday","Thursday","friday" -> System.out.println("Weekday");
			case "Sutarday","Sunday" -> System.out.println("Weekend");
			default -> System.out.println("Unknown");
		}
		
		
		String result = switch(day) {
			case "Monday","Tuasday","Wednesday","Thursday","friday" -> "7am";
			case "Sutarday","Sunday" -> "10am";
			default ->	"unknown";
		};
		
		System.out.println(result);
	}
}	
