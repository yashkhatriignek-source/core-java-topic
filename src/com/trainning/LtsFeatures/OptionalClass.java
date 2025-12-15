package com.trainning.LtsFeatures;
import java.util.Optional;

public class OptionalClass {

	public static void main(String[] args) {
		
	String value = "java";
		
	Optional<String> optional =	Optional.ofNullable(value);
	
	System.out.println(optional);
	
	System.out.println(optional.isPresent());
//	System.out.println(optional.get());
	
	System.out.println(optional.orElse("No value"));
	}
}
