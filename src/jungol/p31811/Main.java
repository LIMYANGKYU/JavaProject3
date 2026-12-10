package jungol.p31811;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        int age = sc.nextInt();

        if(str.equals("M")) {
            if(age>=18) {
                System.out.println("MAN");
            }else{
                System.out.println("BOY");
            }
        }else {
            if( age>=18) {
                System.out.println("WOMAN");
            }else {
                System.out.println("GIRL");
            }
        }
    }
}
