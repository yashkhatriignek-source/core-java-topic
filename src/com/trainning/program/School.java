package com.trainning.program;

public class School {

	private String rules;
	
	private int rooms;
	
	public void setRules(String Rules) {
		this.rules = Rules;
	}
	
	public String getRules() {
		return rules;
	}
	
	public int getRooms() {
		return rooms;
	}

	public void setRooms(int rooms) {
		this.rooms = rooms;
	}

	public static void main(String[] args) {
	
		School school = new School();
		school.setRooms(4);
		school.setRules("don't fun in lectue ");
		System.out.println("Rules : " +school.getRules()+
				", Rooms : " +school.getRooms());
		
		Student s1 = new Student();
		
		System.out.println("Teacher name : " +s1.getTname());
		s1.printSubjects();
		
		s1.setsName("Yash");
		s1.setsStd(12);
		
		System.out.println("Student name : " +s1.getsName()+
				", Standard : " +s1.getsStd());
	}
}
