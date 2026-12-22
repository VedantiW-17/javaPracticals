package assignment21dec;

import java.util.Scanner;

public class Truck extends Vehicle {

    private double loadCapacity;
    private int numberOfWheels;
    private String truckType;
    
    public static Scanner sc=new Scanner(System.in);

    public Truck() {
        super();
    }

    public Truck(String brand, String model, String color, double price) {
        super(brand, model, color, price);
    }

    public Truck(String brand, String model, String color, double price,
            double loadCapacity, int numberOfWheels, String truckType) {

        super(brand, model, color, price);
        this.loadCapacity = loadCapacity;
        this.numberOfWheels = numberOfWheels;
        this.truckType = truckType;
    }

    public double getLoadCapacity() {
        return loadCapacity;
    }

    public void setLoadCapacity(double loadCapacity) {
        this.loadCapacity = loadCapacity;
    }

    public int getNumberOfWheels() {
        return numberOfWheels;
    }

    public void setNumberOfWheels(int numberOfWheels) {
        this.numberOfWheels = numberOfWheels;
    }

    public String getTruckType() {
        return truckType;
    }

    public void setTruckType(String truckType) {
        this.truckType = truckType;
    }

    public void acceptTruckData() {

        acceptData();

        System.out.println("Enter the Load Capacity:- ");
        setLoadCapacity(sc.nextDouble());

        System.out.println("Enter the Number Of Wheels:- ");
        setNumberOfWheels(sc.nextInt());

        sc.nextLine();

        System.out.println("Enter the Truck Type:- ");
        setTruckType(sc.nextLine());
    }

    public void displayTruckData() {

        displayData();

        System.out.println("Load Capacity:- " + getLoadCapacity());
        System.out.println("Number Of Wheels:- " + getNumberOfWheels());
        System.out.println("Truck Type:- " + getTruckType());
    }
}


