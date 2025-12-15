package com.trainning.coreJava;

public class ThreadMethod {
	
	public static void main(String[] args) throws InterruptedException {

		MyRunnable myRunnable = new MyRunnable();
		Thread thread = new Thread(myRunnable);
		Thread thread1 = new Thread(myRunnable);
		thread.start();
		thread.join();  // join method
		
		thread1.start();
		thread1.join();
		
		System.out.println("Thread has finished execution..");
	}
}
class MyRunnable implements Runnable{
	
	public void run() {
		for (int i = 0; i < 5; i++) {
			System.out.println(Thread.currentThread().getName() + ":" + i);
		
			try {
				Thread.sleep(100);   // sleep method
			} catch (InterruptedException e) {
				e.printStackTrace();
				}
			}
		}
	}