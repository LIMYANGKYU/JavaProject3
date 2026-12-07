package jungol.p571;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         double r = sc.nextInt();
         double area = Earth.calculateAreaByRadius(r);
         System.out.printf("%.2f\n",area);

    }
//
//    public double getArea(int r) {
//        double area = r * r * 3.14;
//
//        return area;
//    }
}

class Earth {
    private static final double PI = 3.14;

    static double calculateAreaByRadius(double radius) {
        return radius * radius * PI;
    }
}
