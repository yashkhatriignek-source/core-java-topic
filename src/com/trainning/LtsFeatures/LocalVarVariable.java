package com.trainning.LtsFeatures;

import java.lang.invoke.VarHandle;
import java.util.List;

public class LocalVarVariable {
	
	// can't pass to parameter variable 
//	public void localVar(var a, var b) {
//	}
	public static void main(String[] args) {
		
		var language = "Java";
		var a=2; //can't write without initializer
		var arr = new int[10];
		var obj = new Test(); // pass reference object	
		
		
		var names = List.of("Yash", "Bhargav", "prem", "Parth"); 
	      for (var name : names) {
	         System.out.println(name);
	      }
	}	
}	
class Test{
	
}
