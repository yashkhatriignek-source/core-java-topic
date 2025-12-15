package com.trainning.collection;

import java.util.HashSet;
import java.util.List;

import java.util.HashSet;

public class Teacher {

    private int teacherId;
    private String teacherName;
    private HashSet<String> subjects;

    public Teacher(int teacherId,String teacherName) {
        this.teacherId=teacherId;
        this.teacherName=teacherName;
        this.subjects=new HashSet<>();
    }

    public int getTeacherId() {
        return teacherId;
    }
    public String getTeacherName() {
        return teacherName;
    }
    public void setSubject(String subject){
        subjects.add(subject);
    }
    public HashSet<String> getSubject(){
        return subjects;
    }
}