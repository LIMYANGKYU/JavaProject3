package jungol.p31852;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String a = sc.next();

        String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String lower = "abcdefghijklmnopqrstuvwxyz";
        String number = "0123456789";

        for (int i = 0; i < a.length(); i++) {
            String text = a.substring(i, i + 1);

            if (upper.indexOf(text) != -1) {
                int index = upper.indexOf(text);
                System.out.print(lower.substring(index, index + 1));
            } else if (lower.indexOf(text) != -1) {
                System.out.print(text);
            } else if (number.indexOf(text) != -1) {
                System.out.print(text);
            }
        } 
    }
}



