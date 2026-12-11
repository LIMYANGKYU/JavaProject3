package jungol.p29481;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String a = sc.next();
        String b = sc.next();

        if (a.equals(b)) {
            System.out.println("SAME");
        } else {
            System.out.println("DIFFERENT");
        }

        sc.close();
    }
}