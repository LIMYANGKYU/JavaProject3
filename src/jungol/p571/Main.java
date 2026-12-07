package jungol.p571;

import java.util.Scanner;

public class Main {
    public double getArea(int r) {
        double area = r * r * 3.14;

        return area;
    }

    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         int r = sc.nextInt();

         Main inst = new Main();
         double area = inst.getArea(r);
         System.out.printf("%.2f\n",area);

    }

}
