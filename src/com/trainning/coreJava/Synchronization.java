package com.trainning.coreJava;

public class Synchronization {

	public static void main(String[] args) {
		
		 Counter counter = new Counter();

	       Cthread t1 = new Cthread(counter);
	       Cthread t2 = new Cthread(counter);

	       t1.start();
	       t2.start();

	       try {
	       t1.join();
	       t2.join();

	       }catch (InterruptedException e){
	           System.out.println(e);
	       }
	       System.out.println(counter.getCount());
	}
}