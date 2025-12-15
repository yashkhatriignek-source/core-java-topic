package com.trainning.program;

public class BankAccount {

    int balance= 5000;

    public synchronized void Withdraw(String userName, int amount){

        if (balance>=amount){
            System.out.println(amount+ userName+" withdraw Successfully");
        balance -= amount;
        }else {
            System.out.println("withdraw failed!");
        }
    }
}


