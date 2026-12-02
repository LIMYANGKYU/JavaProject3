package jungol.p25152;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();

        if (a > 0) {
            System.out.print("positive number:");
            System.out.print(a);
        } else {
            System.out.print(a);
        }
    }
}
