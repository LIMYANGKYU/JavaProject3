package jungol.p29491;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        int index = str.indexOf("@");

        if (index > 0 && index < str.length() - 1) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}
