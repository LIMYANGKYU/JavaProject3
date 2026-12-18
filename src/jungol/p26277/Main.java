package jungol.p26277;

import java.util.Scanner;

public class Main {
    static int balance = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < 5; i++) {
            int type = sc.nextInt();
            int money = sc.nextInt();

            if (type == 1) {
                deposit(money);
            } else {
                withdraw(money);
            }
        }

        System.out.println(balance);
    }

    static void deposit(int money) {
         balance += money;
    }

    static void withdraw(int money) {
         if(balance >= money) {
             balance -= money;
         }
    }
}