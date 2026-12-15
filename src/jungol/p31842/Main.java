package jungol.p31842;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);



        int three = 0;
        int five = 0;

        for (int i = 0; i < 10; i++) {
            int a = 0;
            a = sc.nextInt();

            if(a % 3 == 0) {
                three++;

            }

            if (a % 5 == 0) {
                five++;
            }
        }
        System.out.println("Multiples of 3 : " + three);
        System.out.println("Multiples of 5 : " + five);
    }
}