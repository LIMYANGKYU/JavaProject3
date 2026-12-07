package chap3.p8;

public class CellPhone {
    String model;
    String color;

    void powerOn() {
        System.out.println("Power On");
    }

    void powerOff() {
        System.out.println("Power Off");
    }

    void bell() {
        System.out.println("bell ring");
    }

    void sendVoice(String message) {
        System.out.println("Send message = " + message);
    }

    void receiveVoice(String message) {
        System.out.println("Receive Massage : " + message);
    }

    void hangUp() {
        System.out.println("Hang Up");
    }
}
