package com.trainning.coreJava;

public class LearnThread  {

	public static void main(String[] args) {
		
		MyThread t1 = new MyThread();
		t1.start();
		System.out.println("the main thread is execute");
		
	// using Runnable interface
		
//		MyThread2 t2 = new MyThread2();
//		Thread thread = new Thread(t2);
//		thread.start();
		
		Thread thread = new Thread(new MyThread2());
		Thread thread1 = new Thread(new MyThread2());
		
		// Set a thread priority
		thread.setPriority(Thread.MIN_PRIORITY); // Minimum priority
		thread1.setPriority(Thread.MAX_PRIORITY); // Maximum priority
		thread.start();
		thread1.start();
	}
}
//using extend Thread class
class MyThread extends Thread {
	@Override
	public void run() {
		for (int i = 0; i < 10; i++) {
			System.out.println("MyThread execute..");
		}
	}	
}
class MyThread2 implements Runnable{
	@Override
	public void run() { 
		for (int i = 0; i < 10; i++) {	
			Thread thread = Thread.currentThread();
			System.out.println("Runnable Thread execute.." + thread.getName());
		}
	}
}