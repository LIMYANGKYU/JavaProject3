package jungol.p31869;

public class Main {
    public static void main(String[] args) {
        int[][] a = new int[5][5];

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (i == 0 || j == 0) {
                    a[i][j] = 1;
                } else {
                    a[i][j] = a[i - 1][j] + a[i][j - 1];
                }
                System.out.print(a[i][j]);
                if (j < 4) System.out.print(" ");
            }
            System.out.println();
        }
    }
}