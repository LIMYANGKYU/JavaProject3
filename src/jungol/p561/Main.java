package jungol.p561;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[10];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        int max = 0;
        int min = 10000;
        for (int num : arr) {
            if (num < 100) {
                if (num > max) max = num;
            } else {
                if (num < min) min = num;
            }
        }

        if (max == 0) max = 100;
        if (min == 10000) min = 100;

        System.out.println(max + " " + min);

    }
}
