package jungol.p29483;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.next();

        if(a.length() >= 5) {
            System.out.println("LONG");

        }else{
            System.out.println("SHORT");
        }
    }
}
