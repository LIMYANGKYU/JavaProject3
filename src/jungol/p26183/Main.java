package jungol.p26183;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            int N = sc.nextInt();

            if (N < -10 || N > 10) {
                continue;
            }
            if (N == 0) {
                break;
            }
            if (N > 0) {
                System.out.println("Positive");
            }
            else {
                System.out.println("Negative");
            }
        }
    }
}