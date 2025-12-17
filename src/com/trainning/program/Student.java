package com.trainning.program;

class Student extends Teacher{
	
	String sName;
	int sStd;
	
	public String getsName() {
		return sName;
	}
	public void setsName(String sName) {
		this.sName = sName;
	}
	public int getsStd() {
		return sStd;
	}
	public void setsStd(int sStd) {
		this.sStd = sStd;
	}	
}