package com.trainning.program;

import java.util.Scanner;

public class BankAcc {

    private int balance=500;
    private int withdrawAmount;
    private int dipositAmounnt;

    public int getBalance() {
        return balance;
    }
    public void setWithdrawAmount(int withdrawAmount){
        this.withdrawAmount = withdrawAmount;
        this.balance -= withdrawAmount;
    }
    public int getWithdrawAmount() {
        return withdrawAmount;
    }
    public void setDipositAmounnt(int dipositAmounnt){
        this.dipositAmounnt = dipositAmounnt;
        this.balance+= dipositAmounnt;
    }

    public static void main(String[] args) {
        BankAcc b1 = new BankAcc();

        Scanner sc = new Scanner(System.in);
        System.out.println("Balance Amount: "+b1.balance);
        System.out.println("Enter Withdraw Amount: ");
        b1.setWithdrawAmount(sc.nextInt());
        System.out.println(b1.getWithdrawAmount()+"$ Successfully Withdrawal");

        System.out.println("Enter Diposit Amount: ");
        b1.setDipositAmounnt(sc.nextInt());
        System.out.println("Balance Amount now: "+b1.balance);
    }
}
