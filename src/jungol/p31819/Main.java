package jungol.p31819;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] arr = {"J", "U", "N", "G", "O", "L"};
        String input = sc.next();

        int index = -1;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i].equals(input)) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            System.out.println("none");
        } else {
            System.out.println(index);
        }
    }
}