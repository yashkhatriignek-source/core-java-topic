package com.trainning.program;

public class OddEvenThread {

    int number = 1;
    int max = 10;

    // Method to print even numbers
    public synchronized void printEven() {
        while (number <= max) {
            if (number % 2 == 0) {
                System.out.println("Even: " + number);
            }
            number++;
        }
    }
    // Method to print odd numbers
    public synchronized void printOdd() {
        while (number <= max) {
            if (number % 2 != 0) {
                System.out.println("Odd: " + number);
            }
                number++;
        }
    }
        public static void main (String[]args) {
        OddEvenThread o1 =  new OddEvenThread();

        Thread t1 = new Thread(()->o1.printEven());
        Thread t2 = new Thread(()->o1.printOdd());

        t1.start();
        t2.start();
        }
}
