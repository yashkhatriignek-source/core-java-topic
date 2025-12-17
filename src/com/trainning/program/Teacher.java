package com.trainning.program;

class Teacher extends School{
	
	   private String Tname="Xyz";
	   private String[] subjects = {"s1","s2","s3"};
		
		public void printSubjects() {
			for (String s : subjects) {
				System.out.println(s+", ");
			}
		}
		public String getTname() {
			return Tname;
		}
	}