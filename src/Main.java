import factory.*;
import product.Car;

public class Main {
    public static void main(String[] args) {

        // ---------- Factory Method ----------
        System.out.println("=== Factory Method Demo ===");
        Car sedan = CarFactory.createCar("sedan");
        sedan.drive();

        Car suv = CarFactory.createCar("suv");
        suv.drive();

        Car sportsCar = CarFactory.createCar("sportscar");
        sportsCar.drive();


        // ---------- Abstract Factory ----------
        System.out.println("\n=== Abstract Factory Demo ===");
        AbstractCarFactory sedanFactory = new SedanFactory();
        Car sedan2 = sedanFactory.createCar();
        sedan2.drive();

        AbstractCarFactory suvFactory = new SUVFactory();
        Car suv2 = suvFactory.createCar();
        suv2.drive();

        AbstractCarFactory sportsCarFactory = new SportCarFactory();
        Car sportsCar2 = sportsCarFactory.createCar();
        sportsCar2.drive();
    }
}
