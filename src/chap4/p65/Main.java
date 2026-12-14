package chap4.p65;

import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int[] answer = new int[3];
        int[] input = new int[3];

        // 컴퓨터가 중복되지 않는 숫자 3개 생성
        for (int i = 0; i < 3; i++) {
            answer[i] = random.nextInt(9) + 1;

            for (int j = 0; j < i; j++) {
                if (answer[i] == answer[j]) {
                    i--;
                    break;
                }
            }
        }

        System.out.println("=== 숫자 야구 게임 ===");

        int count = 0;

        while (true) {
            count++;

            System.out.print("숫자 3개 입력: ");

            for (int i = 0; i < 3; i++) {
                input[i] = sc.nextInt();
            }

            int strike = 0;
            int ball = 0;

            // 스트라이크와 볼 판정
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {

                    if (input[i] == answer[j]) {
                        if (i == j) {
                            strike++;
                        } else {
                            ball++;
                        }
                    }
                }
            }

            System.out.println(strike + " 스트라이크 "
                    + ball + " 볼");

            // 정답이면 게임 종료
            if (strike == 3) {
                System.out.println("정답입니다!");
                System.out.println(count + "번 만에 성공!");
                break;
            }
        }

        sc.close();
    }
}