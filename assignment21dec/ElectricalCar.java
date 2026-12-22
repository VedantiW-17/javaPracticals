package assignment21dec;

import java.util.Scanner;

public class ElectricalCar extends Car {

    private double batteryCapacity;
    private int drivingRange;
    private double chargingTime;
    
    public static Scanner sc=new Scanner(System.in);

    public ElectricalCar() {
        super();
    }

    public ElectricalCar(String brand, String model, String color, double price,
            int numberOfDoors, int numberOfSeats, String fuelType) {

        super(brand, model, color, price, numberOfDoors, numberOfSeats, fuelType);
    }

    public ElectricalCar(String brand, String model, String color, double price,
            int numberOfDoors, int numberOfSeats, String fuelType,
            double batteryCapacity, int drivingRange, double chargingTime) {

        super(brand, model, color, price, numberOfDoors, numberOfSeats, fuelType);

        this.batteryCapacity = batteryCapacity;
        this.drivingRange = drivingRange;
        this.chargingTime = chargingTime;
    }

    public double getBatteryCapacity() {
        return batteryCapacity;
    }

    public void setBatteryCapacity(double batteryCapacity) {
        this.batteryCapacity = batteryCapacity;
    }

    public int getDrivingRange() {
        return drivingRange;
    }

    public void setDrivingRange(int drivingRange) {
        this.drivingRange = drivingRange;
    }

    public double getChargingTime() {
        return chargingTime;
    }

    public void setChargingTime(double chargingTime) {
        this.chargingTime = chargingTime;
    }

    public void acceptElectricalCarData() {

        acceptCarData();

        System.out.println("Enter the Battery Capacity:- ");
        setBatteryCapacity(sc.nextDouble());

        System.out.println("Enter the Driving Range:- ");
        setDrivingRange(sc.nextInt());

        System.out.println("Enter the Charging Time:- ");
        setChargingTime(sc.nextDouble());

        sc.nextLine();
    }

    public void displayElectricalCarData() {

        displayCarData();

        System.out.println("Battery Capacity:- " + getBatteryCapacity());
        System.out.println("Driving Range:- " + getDrivingRange());
        System.out.println("Charging Time:- " + getChargingTime());
    }
}


