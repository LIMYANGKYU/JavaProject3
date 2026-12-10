package jungol.p557;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] A = new String[10];

        for (int i = 0; i < 10; i++) {
            A[i] = sc.next();
        }

        System.out.printf("%s %s %s", A[0], A[3], A[6]);

    }
}