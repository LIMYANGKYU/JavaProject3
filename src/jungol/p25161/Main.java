package jungol.p25161;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if (n == 1) {
            System.out.println("SPRING");
        } else if (n == 2) {
            System.out.println("SUMMER");
        } else if (n == 3) {
            System.out.println("AUTUMN");
        } else if (n == 4) {
            System.out.println("WINTER");
        }
        else {
            System.out.println("UNKNOWN");
        }
    }
}
