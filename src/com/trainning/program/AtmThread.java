package com.trainning.program;

public class AtmThread implements Runnable{

    BankAccount bankAccount;
    String userName;
    int amount;
   public AtmThread(BankAccount bankAccount, String userName, int amount){
       this.bankAccount = bankAccount;
       this.userName = userName;
       this.amount = amount;
   }

    @Override
    public void run() {
        bankAccount.Withdraw(userName,amount);
    }

    public static void main(String[] args) {
        BankAccount bank = new BankAccount();

        Thread t1 = new Thread(new AtmThread(bank,"User-1",2000));
        Thread t2 = new Thread(new AtmThread(bank,"User-2",500));
        Thread t3 = new Thread(new AtmThread(bank,"User-3",1000));

        t1.start();
        t2.start();
        t3.start();


    }
}
