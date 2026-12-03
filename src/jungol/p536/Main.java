package jungol.p536;

public class Main {
    public static void main(String[] args) {
        int i = 1;
        while (i <= 15) {
            System.out.println(i);
            i++;
        }

        for (int j = 1; j <= 15; j++) {

            System.out.println(j);
        }

        int k = 1;
        do {
            System.out.println(k++);
        } while (k <= 15);
    }
}

