package chap2.p84;

public class Car {
    String company = "Hyundai";
    String model;
    String color;
    int maxSpeed;

    Car(){

    }

    Car(String model) {
        this.model = model;
    }

    Car(String model,String color) {
        this.model = model;
        this.color = color;
    }

    Car(String model,String color, int maxSpeed) {
        this.model = model;
        this.color = color;
        this.maxSpeed = maxSpeed;
    }

    public static void main(String[] args) {
         Car car1 = new Car();
         System.out.println("car1.compant :" + car1.company);
         System.out.println();

         Car car2 = new Car("Sonata");
         System.out.println("car2.compant :" + car2.company);
         System.out.println("car2.model :" + car2.model);
         System.out.println();

        Car car3 = new Car("Sonata","red");

        System.out.println("car3.compant :" + car3.company);
        System.out.println("car3.model :" + car3.model);
        System.out.println("car3.color :" + car3.color);
        System.out.println();

        Car car4 = new Car("Sonata","red",190);

        System.out.println("car4.compant : " + car4.company);
        System.out.println("car4.model : " + car4.model);
        System.out.println("car4.color : " + car4.color);
        System.out.println("car4.maxSpeed : "+ car4.maxSpeed);
        System.out.println();



    }
}

