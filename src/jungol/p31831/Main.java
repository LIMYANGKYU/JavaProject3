package jungol.p31831;
import java.util.Scanner;

public class Main {

    public static double power(int a, int b) {
        double result = 1;

        for (int i = 0; i < b; i++) {
            result *= a;
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        double result = power(a, b);

        System.out.printf("%.0f%n", result);
    }
}

