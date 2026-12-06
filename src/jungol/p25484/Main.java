package jungol.p25484;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        {
            Scanner sc = new Scanner(System.in);

            int[] A = new int[10];
            for (int i = 0; i < 10; i++) {
                A[i] = sc.nextInt();
            }
            System.out.printf("%d %d %d", A[2], A[4], A[9]);
        }
    }
}
