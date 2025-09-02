package aplication;

import entities.Account;
import exception.DomainException;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        int number;
        String holder;
        double balance;
        double withdrawLimit;
        double amount;

        System.out.println("enter the account data: ");
        System.out.println("Number: ");
        number = sc.nextInt();
        sc.nextLine();
        System.out.println("Holder: ");
        holder = sc.nextLine();
        System.out.println("Initial balance: ");
        balance = sc.nextDouble();
        System.out.println("withdraw limit: ");
        withdrawLimit = sc.nextDouble();
        Account acc = new Account(number,holder,balance,withdrawLimit);
        System.out.println();
        System.out.print("Enter amount for withdraw:");
        amount = sc.nextDouble();

        try {
            acc.withdraw(amount);
            System.out.printf("New balance:  %.2f%n", acc.getBalance());
        }catch (DomainException e) {
            System.out.println(e.getMessage());
        }



        sc.close();
    }
}
