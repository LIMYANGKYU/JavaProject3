package jungol.p31787;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Player[] parr;
        int t = sc.nextInt();
        parr = new Player[t];

        for (int test = 0; test < t; test++) {
            String name = sc.next();
            int level = sc.nextInt();
            int health = sc.nextInt();

            Player player = new Player(name, level, health);
            parr[test] = player;
            //System.out.println(player.getName() + " " + player.getLevel() + " " + player.getHealth());

       //     for (int test = 0; test < t; test++) {
                System.out.println(parr[test].getName() + " "+ parr[test].getLevel() + " " + parr[test].getHealth() );
            }
        }
    }


