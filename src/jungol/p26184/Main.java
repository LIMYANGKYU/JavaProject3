package jungol.p26184;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pwd = sc.nextInt();

        while (true) {
            int userpwd = sc.nextInt();

            if (pwd == userpwd) {
                System.out.println("Correct");
                break;
            } else {
                System.out.println("Wrong");
            }

        }

    }
}
