package jungol.p153;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[100];   // 정수 100개를 담을 수 있는 배열
        int count = 0;              // 지금까지 저장한 개수

        while (count < 100) {
            int num = sc.nextInt();
            if (num == -1) break;   // -1이 들어오면 입력 중단 (저장하지 않음)
            arr[count++] = num;
        }

        // 마지막 3개의 시작 위치 (3개 미만이면 0부터)
        int start = Math.max(0, count - 3);

        for (int i = start; i < count; i++) {
            System.out.print(arr[i] + " ");
        }

        sc.close();
    }
}