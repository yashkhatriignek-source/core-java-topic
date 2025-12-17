package com.trainning.coreJava;

public class Counter {
	 private int count = 0;

	    public synchronized void Inchrement() { 
//	        synchronized (this) {
//	            count++;
//	        }
	         count++;
	    }
	    
	    public int getCount() {
	        return count;
	    }
}
