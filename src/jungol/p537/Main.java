package jungol.p537;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int inp = sc.nextInt();

        if (inp >= 1 && inp <= 100) {
            int i = 1;
            int sum = 0;

            while (i <= inp) {
                sum += i;
                i++;
            }

            System.out.println(sum);
        }else{
            System.out.println("100 초과 입력은 출력 불가합니다.");
        }
    }
}