package com.trainning.collection;

import java.util.HashMap;

public class School{

    private String schoolName;
    private HashMap<Integer,Student> students;
    private HashMap<Integer,Teacher> teachers;

    public School(String schoolName){
        this.schoolName=schoolName;
        this.students=new HashMap<>();
        this.teachers= new HashMap<>();
    }

    public String getSchoolName() {
        return schoolName;
    }

    public void setStudents(Student student) {
        students.put(student.getStudId(), student);
    }

    public void setTeachers(Teacher teacher) {
        teachers.put(teacher.getTeacherId(),teacher);
    }

    public HashMap<Integer, Student> getStudents() {
        return students;
    }

    public HashMap<Integer, Teacher> getTeachers() {
        return teachers;
    }

    public static void main(String[] args) {	

        School school = new School("Sardar Patel School");

        System.out.println("School Name: " +school.getSchoolName());

        Student s1 = new Student(1,"Yash");
        s1.setStudMarks(89);
        s1.setStudMarks(72);
        s1.setStudMarks(91);

        System.out.println("Students Id: " +s1.getStudId() + ", Name: " +s1.getStudName()+
        ", Marks: " +s1.getStudMarks());

        Teacher t1 = new Teacher(1,"xyz");
        t1.setSubject("Java");
        t1.setSubject("Python");
        t1.setSubject("Html");

        System.out.println("Teacher Id: " +t1.getTeacherId() + ", Name : " +t1.getTeacherName()+
                ", Subjects: " +t1.getSubject());

        school.setStudents(s1);
        school.setTeachers(t1);

    }
}
