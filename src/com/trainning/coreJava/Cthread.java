package com.trainning.coreJava;

public class Cthread extends Thread{   

	   private Counter counter;

	   public Cthread(Counter counter){
	        this.counter = counter;
	   }
	    @Override
	    public void run() {
	       for (int i = 0; i<1000;i++){
	           counter.Inchrement();
	       }
	    }
	}