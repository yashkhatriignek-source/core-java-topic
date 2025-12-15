package com.trainning.LtsFeatures;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class DateAndTimeApi {

	public static void main(String[] args) {
		
	// Display current date
	LocalDate currentDate =	LocalDate.now();
	System.out.println(currentDate);	
	
	//Display current time
	LocalTime currentTime = LocalTime.now();
	System.out.println(currentTime);
	
	//Display both date and time
	LocalDateTime currentDateTime = LocalDateTime.now();
	System.out.println("Befor Formate: "+ currentDateTime);
	
	DateTimeFormatter formated = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
	String formatedDateTime = currentDateTime.format(formated);
	System.out.println("After Formate : " + formatedDateTime);
	
	
	ZonedDateTime date1 =  ZonedDateTime.parse("2025-12-10T10:15:30+05:30[Asia/Kolkata]");
	System.out.println("date1: "+ date1);
	
	ZonedDateTime newYorkTime = ZonedDateTime.now(ZoneId.of("America/New_York"));
	System.out.println("newYorkTiem : "+newYorkTime);
	
	
	}
}
