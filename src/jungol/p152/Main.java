package jungol.p152;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int odd = 0;
        int even = 0;

        for (int i = 1; i <= 10; i++) {
            int num = sc.nextInt();

            if (i % 2 == 1) {
                odd += num;
            } else {
                even += num;
            }

        }
        System.out.println("odd : " + odd);
        System.out.println("even : " + even);
    }
}

