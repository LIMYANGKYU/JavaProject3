package chap2.p74.SedanFactory;


import chap2.p74.Component.Tire;


public class SedanFactory {
    public static void main(String[] args) {
 //       chap2.p74.Component.Tire compoTire = new chap2.p74.Component.Tire();
        Tire compoTire = new Tire();
        compoTire.setSize(20);

        System.out.println(compoTire.getSize());
    }
}
