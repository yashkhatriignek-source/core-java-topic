package com.trainning.collection;

import java.util.ArrayList;

public class Student {

    private int studId;
    private String studName;
    private ArrayList<Integer> studMarks;

    public Student(){

    }
    public Student(int studId,String studName){
        this.studId=studId;
        this.studName=studName;
        this.studMarks= new ArrayList<>();
    }
    public void setStudMarks(int studmarks){
        studMarks.add(studmarks);
    }
    public ArrayList<Integer> getStudMarks(){
       return studMarks;
    }
    public String getStudName() {
        return studName;
    }
    public int getStudId() {
        return studId;
    }
}