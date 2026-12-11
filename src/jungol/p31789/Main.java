package jungol.p31789;

import java.util.Scanner;

class Parcel {
    private String label;
    private int weight;
    private boolean fragile;

    public Parcel(String label, int weight, boolean fragile) {
        this.label = label;
        this.weight = weight;
        this.fragile = fragile;
    }

    public String getLabel() {
        // 운송장 이름을 반환하시오.
        return label;
    }

    public int getWeight() {
        // 무게를 반환하시오.
        return weight;
    }

    public boolean isFragile() {
        // 파손 주의 여부를 반환하시오.
        return fragile;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        for (int test = 0; test < t; test++) {
            String label = sc.next();
            int weight = sc.nextInt();
            boolean fragile = sc.nextBoolean();
            Parcel parcel = new Parcel(label, weight, fragile);
            System.out.println(parcel.getLabel() + " " + parcel.getWeight() + " " + parcel.isFragile());
        }
    }
}
