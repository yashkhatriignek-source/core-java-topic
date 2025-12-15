package com.trainning.LtsFeatures;


record Student (int id,String name) {}

public class RecordClass {

	public static void main(String[] args) {
		
		Student student = new Student(1, "Yash");
		Student student2 = new Student(2, "Parth");
		
		System.out.println(student);
		System.out.println(student2);
		
		Boolean result = student.equals(student2);
		System.out.println(result);
	}
}

