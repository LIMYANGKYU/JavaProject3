package jungol.p185;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String word = sc.next();
        char ch = sc.next().charAt(0);

        int idx = -1;

        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i) == ch) {
                idx = i;
                break;
            }
        }
        if (idx == -1) {
            System.out.println("No");
        } else {
            System.out.println(idx);
        }
    }
}
