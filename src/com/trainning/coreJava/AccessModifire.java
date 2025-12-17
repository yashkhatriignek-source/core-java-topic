package com.trainning.coreJava;

public class AccessModifire {
	
	// default 
	
	String version = "1.5.1";
	boolean processOrder() {
	   return true;
	}
	
	// private : use only in this class
	
	 private String format;

	  private String getFormat() {
	    return this.format;
	  }

	  private void setFormat(String format) {
	    this.format = format;
	  }
	  
	  // protected 
	  protected void printOne() {
		    System.out.println("printOne method of One class.");
		  } 

	public static void main(String[] args) {
		
		Check c1 = new Check();	
//		c1.setFormat("text"); // show the error
	}
}	

class Check extends AccessModifire{
	
}	


