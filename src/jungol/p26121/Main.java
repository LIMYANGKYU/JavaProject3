package jungol.p26121;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        func(a);

        int b = sc.nextInt();
        func(b);
    }

    static void func(int x) {
        System.out.println("func(" + x + ") called");
    }
}
