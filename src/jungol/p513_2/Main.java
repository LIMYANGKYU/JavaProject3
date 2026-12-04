package jungol.p513_2;

public class Main {
    public static void main(String[] args) {
        double yard = 2.1;
        double inch = 10.5;

        double cm1 = yard * 91.44;
        double cm2 = inch * 2.54;

        System.out.printf("%4.1fyd =%6.1fcm\n", yard, cm1);
        System.out.printf("%4.1fin =%5.1fcm\n", inch, cm2);
    }
}