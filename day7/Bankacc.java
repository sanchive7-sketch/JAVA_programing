package day7;

import java.util.Scanner;

class BankAccount {
    private int balance;

    
    BankAccount(int balance) {
        this.balance = balance;
    }

    
    public void deposit(int amount) {
        balance += amount;
    }

    
    public void withdraw(int amount) {
        if (amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Insufficient Balance");
        }
    }


    public int getBalance() {
        return balance;
    }
}

public class Bankacc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int initialBalance = sc.nextInt();
        int depositAmount = sc.nextInt();
        int withdrawAmount = sc.nextInt();

        BankAccount account = new BankAccount(initialBalance);

        account.deposit(depositAmount);
        account.withdraw(withdrawAmount);

        System.out.println(account.getBalance());

        sc.close();
    }
}

